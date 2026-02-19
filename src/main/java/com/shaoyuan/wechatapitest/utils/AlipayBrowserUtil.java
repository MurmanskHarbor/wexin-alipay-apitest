package com.shaoyuan.wechatapitest.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class AlipayBrowserUtil {

    public static void openInBrowser(String htmlContent) {
        if (htmlContent == null || htmlContent.isEmpty()) {
            return;
        }

        try {
            // 1. 创建临时文件
            Path tempFilePath = Files.createTempFile("alipay_form_", ".html");
            File tempFile = tempFilePath.toFile();
            Files.write(tempFilePath, htmlContent.getBytes(StandardCharsets.UTF_8));

            // 2. Windows 专属暴力唤起法：直接调用 cmd 执行 'start' 命令
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("win")) {
                // cmd /c start 表示打开文件或 URL，它会自动找系统默认浏览器
                Runtime.getRuntime().exec("cmd /c start " + tempFile.getAbsolutePath());
                System.out.println("🚀 [Windows 助手] 已通过 CMD 强制唤起浏览器");
            } else {
                // 如果你以后换了 Mac，这段代码也能兼容
                Runtime.getRuntime().exec("open " + tempFile.getAbsolutePath());
            }

            // 保持文件存在，直到 JVM 退出
            tempFile.deleteOnExit();

        } catch (IOException e) {
            System.err.println("❌ 唤起失败: " + e.getMessage());
        }
    }
}