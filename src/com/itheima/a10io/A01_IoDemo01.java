package com.itheima.a10io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * IO 流第一课：模型 + 四个基础类
 * <p>
 * 本程序在系统临时目录下建 io-demo 文件夹做实验，不会污染项目。
 */
public class A01_IoDemo01 {

    static final File DIR = new File(System.getProperty("java.io.tmpdir"), "io-demo");

    public static void main(String[] args) throws IOException {
        if (!DIR.exists()) DIR.mkdirs();
        File txt = new File(DIR, "a.txt");

        // ---------- 1. 字节流写文件 ----------
        System.out.println("=== 1. 字节流写文件（FileOutputStream）===");
        byte[] data = "Hello IO 你好".getBytes(StandardCharsets.UTF_8);
        try (FileOutputStream fos = new FileOutputStream(txt)) {
            fos.write(data);
        }
        System.out.println("写入 " + data.length + " 个字节");

        // ---------- 2. 字节流读文件 ----------
        System.out.println();
        System.out.println("=== 2. 字节流读文件（FileInputStream + 数组）===");
        try (FileInputStream fis = new FileInputStream(txt)) {
            byte[] buf = new byte[1024];
            int len = fis.read(buf);
            System.out.println("读回：" + new String(buf, 0, len, StandardCharsets.UTF_8));
        }

        // ---------- 3. 性能：单字节 vs 数组 ----------
        System.out.println();
        System.out.println("=== 3. 拷贝 5MB 文件：单字节 vs 数组 ===");
        File big = new File(DIR, "big.dat");
        try (FileOutputStream out = new FileOutputStream(big)) {
            byte[] chunk = new byte[8192];
            for (int i = 0; i < 640; i++) {
                out.write(chunk);
            }
        }
        System.out.println("大文件大小：" + big.length() / 1024 / 1024 + " MB");

        long t1 = System.nanoTime();
        copyByByte(big, new File(DIR, "copy1.dat"));
        long t2 = System.nanoTime();

        long t3 = System.nanoTime();
        copyByArray(big, new File(DIR, "copy2.dat"));
        long t4 = System.nanoTime();

        long ms1 = (t2 - t1) / 1_000_000;
        long ms2 = (t4 - t3) / 1_000_000;
        System.out.println("单字节逐个拷贝 : " + ms1 + " ms");
        System.out.println("8KB 数组批量   : " + ms2 + " ms");
        System.out.println("相差 " + (ms2 == 0 ? "数百" : (ms1 / Math.max(ms2, 1))) + " 倍");

        // ---------- 4. 字节流读中文会碎 ----------
        System.out.println();
        System.out.println("=== 4. 用字节流把每个字节硬转成字符 ===");
        StringBuilder broken = new StringBuilder();
        try (FileInputStream fis = new FileInputStream(txt)) {
            int b;
            while ((b = fis.read()) != -1) {
                broken.append((char) b);          // 一个字节 = 半个汉字，必乱
            }
        }
        System.out.println("结果：" + broken);

        // ---------- 5. 字符流读同样的文件 ----------
        System.out.println();
        System.out.println("=== 5. 用字符流读同样的文件（FileReader）===");
        try (FileReader fr = new FileReader(txt, StandardCharsets.UTF_8)) {
            char[] buf = new char[1024];
            int len = fr.read(buf);
            System.out.println("结果：" + new String(buf, 0, len));
        }

        // ---------- 6. 字符流写文件 ----------
        System.out.println();
        System.out.println("=== 6. 字符流写文件（FileWriter）===");
        File out = new File(DIR, "a0.txt");
        try (FileWriter fw = new FileWriter(out, StandardCharsets.UTF_8)) {
            fw.write("第一行\n");
            fw.write("第二行\n");
        }   // try-with-resources 结束时自动 close，内容才会真正落盘
        try (FileReader fr = new FileReader(out, StandardCharsets.UTF_8)) {
            char[] buf = new char[1024];
            int len = fr.read(buf);
            System.out.print("读回：\n" + new String(buf, 0, len));
        }

        System.out.println();
        System.out.println("实验目录：" + DIR.getAbsolutePath());
    }

    /** 单字节拷贝 */
    static void copyByByte(File src, File dest) throws IOException {
        try (FileInputStream in = new FileInputStream(src);
             FileOutputStream out = new FileOutputStream(dest)) {
            int b;
            while ((b = in.read()) != -1) {
                out.write(b);
            }
        }
    }

    /** 数组拷贝 */
    static void copyByArray(File src, File dest) throws IOException {
        try (FileInputStream in = new FileInputStream(src);
             FileOutputStream out = new FileOutputStream(dest)) {
            byte[] buf = new byte[8192];
            int len;
            while ((len = in.read(buf)) != -1) {
                out.write(buf, 0, len);          // 注意是 len，不是 buf.length
            }
        }
    }
}
