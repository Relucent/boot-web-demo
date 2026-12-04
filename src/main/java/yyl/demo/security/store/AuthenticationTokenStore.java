package yyl.demo.security.store;

import java.time.Duration;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.relucent.base.common.identifier.IdUtil;

import yyl.demo.properties.WebSecurityProperties;
import yyl.demo.security.model.AccessToken;
import yyl.demo.security.model.UserPrincipal;

/**
 * 身份验证令牌存储器
 */
public class AuthenticationTokenStore {

    // ==============================Fields===========================================
    /** 登录令牌 → 用户信息 */
    private final Cache<String, UserPrincipal> userPrincipalCache;
    /** 用户ID → 该用户持有的令牌集合，用于用户状态/权限变更时批量失效 */
    private final Map<String, Set<String>> userTokenIndex = new ConcurrentHashMap<>();

    // ==============================Constructors=====================================
    /**
     * 构造函数
     * @param properties 配置参数
     */
    public AuthenticationTokenStore(WebSecurityProperties properties) {
        Duration ttl = properties.getAccessTokenTtl();
        Duration maxIdleTime = properties.getAccessTokenMaxIdleTime();
        Caffeine<String, UserPrincipal> builder = Caffeine.newBuilder()//
                .maximumSize(100_000) // 防攻击/防OOM （10万个缓存上限）
                .expireAfterWrite(ttl.toMillis(), TimeUnit.MILLISECONDS)//
                .expireAfterAccess(maxIdleTime.toMillis(), TimeUnit.MILLISECONDS)//
                .removalListener((token, principal, cause) -> {
                    // 令牌过期或被移除时同步清理反向索引，避免索引无限增长
                    if (principal != null) {
                        Set<String> tokens = userTokenIndex.get(principal.getId());
                        if (tokens != null) {
                            tokens.remove(token);
                            if (tokens.isEmpty()) {
                                userTokenIndex.remove(principal.getId(), tokens);
                            }
                        }
                    }
                });
        userPrincipalCache = builder.build();
    }

    // ==============================Methods==========================================
    /**
     * 存储用户信息，并获得身份令牌
     * @param principal 用户信息
     * @return 访问令牌信息
     */
    public AccessToken putPrincipal(UserPrincipal principal) {

        // 匿名用户
        if (UserPrincipal.isAnonymousUser(principal)) {
            return null;
        }
        String tokenValue = IdUtil.uuid32();
        AccessToken token = new AccessToken();
        token.setValue(tokenValue);
        userPrincipalCache.put(tokenValue, principal);
        userTokenIndex.computeIfAbsent(principal.getId(), key -> ConcurrentHashMap.newKeySet()).add(tokenValue);
        return token;
    }

    /**
     * 根据访问令牌获取用户信息
     * @param tokenValue 访问令牌值
     * @return 用户信息
     */
    public UserPrincipal getPrincipal(String tokenValue) {
        return userPrincipalCache.getIfPresent(tokenValue);
    }

    /**
     * 移除访问令牌
     * @param tokenValue 访问令牌值
     */
    public void removeToken(String tokenValue) {
        if (StringUtils.isNotEmpty(tokenValue)) {
            userPrincipalCache.invalidate(tokenValue);
        }
    }

    /**
     * 批量失效指定用户持有的全部令牌。<br>
     * 用户被禁用/删除/改密/调整角色后必须调用，否则旧令牌在有效期内仍可继续使用旧权限。
     * @param userIds 用户ID集合
     */
    public void invalidateByUserIds(Collection<String> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return;
        }
        for (String userId : userIds) {
            if (StringUtils.isEmpty(userId)) {
                continue;
            }
            Set<String> tokens = userTokenIndex.remove(userId);
            if (tokens != null) {
                for (String token : tokens) {
                    userPrincipalCache.invalidate(token);
                }
            }
        }
    }
}
