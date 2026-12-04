package yyl.demo.component;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;

import org.springframework.stereotype.Component;

import com.github.relucent.base.common.io.FileUtil;
import com.github.relucent.base.common.io.IoUtil;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import yyl.demo.properties.FileStoreProperties;

/**
 * 对象存储服务
 */
@Component
@Slf4j
public class FileStoreComponent {

    // ==============================Fields===========================================
    private final String storeDirectory;

    // ==============================Constructors=====================================
    public FileStoreComponent(FileStoreProperties properties) {
        storeDirectory = properties.getDirectory();
    }

    // ==============================Methods==========================================
    /**
     * 存储文件（如果文件路径已存在，则会覆盖旧文件）
     * @param path  文件路径
     * @param input 文件流
     * @throws UncheckedIOException 存储失败时抛出，由调用方事务回滚，避免产生"有记录无文件"的脏数据
     */
    public void put(String path, InputStream input) {
        try {
            File file = getAbsoluteFile(path);
            File parent = file.getParentFile();
            if (!parent.exists() && !parent.mkdirs()) {
                throw new IOException("无法创建文件目录: " + parent.getAbsolutePath());
            }
            if (!file.exists() && !file.createNewFile()) {
                throw new IOException("无法创建文件: " + file.getAbsolutePath());
            }
            file.setWritable(true, true);
            file.setReadable(true, false);
            try (OutputStream output = FileUtil.openOutputStream(file)) {
                IoUtil.copyLarge(input, output);
            }
        } catch (IOException e) {
            log.error("文件存储失败: {}", path, e);
            throw new UncheckedIOException("文件存储失败: " + path, e);
        }
    }

    /**
     * 删除文件
     * @param path 文件路径
     */
    public void delete(String path) {
        File file = getAbsoluteFile(path);
        FileUtil.deleteQuietly(file);
    }

    /**
     * 获取文件信息
     * @param path 文件路径
     * @return 文件元信息
     */
    public FileMeta get(String path) {
        File file = getAbsoluteFile(path);
        return new FileMeta(file);
    }

    // ==============================ToolMethods======================================
    /**
     * 获得文件对象(绝对路径)
     * @param path 文件路径
     * @return 文件对象
     */
    private File getAbsoluteFile(String path) {
        return new File(storeDirectory, path);
    }

    // ==============================InnerClass=======================================
    @AllArgsConstructor
    public static class FileMeta {

        private final File file;

        public long length() {
            return file.length();
        }

        /**
         * 打开文件输入流
         * @return 输入流，由调用方负责关闭
         * @throws UncheckedIOException 文件不存在或不可读时抛出，不再静默返回 null
         */
        public InputStream openInputStream() {
            try {
                return FileUtil.openInputStream(file);
            } catch (Exception e) {
                log.error("文件读取失败: {}", file.getAbsolutePath(), e);
                IOException cause = e instanceof IOException io ? io : new IOException(e);
                throw new UncheckedIOException("文件读取失败: " + file.getAbsolutePath(), cause);
            }
        }

        /** @return 文件是否真实存在 */
        public boolean exists() {
            return file.exists();
        }
    }
}