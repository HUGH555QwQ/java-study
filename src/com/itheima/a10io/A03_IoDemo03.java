package com.itheima.a10io;

import java.io.*;

public class A03_IoDemo03 {
    public static void main(String[] args) throws IOException {
        // 准备一个 5 字节的文件：A B C D E
        File f = new File(System.getProperty("java.io.tmpdir"), "read-demo.txt");
        try (FileOutputStream out = new FileOutputStream(f)) {
            out.write("ABCDE".getBytes());
        }
        System.out.println("文件内容：ABCDE，共 " + f.length() + " 个字节");
        System.out.println();

        // ============ 方式一 ============
        System.out.println("=== 方式一：read() 一次一个字节 ===");
        try (FileInputStream fis = new FileInputStream(f)) {
            int b;                       // 注意是 int，不是 byte
            int times = 0;
            while ((b = fis.read()) != -1) {
                times++;
                System.out.println("第 " + times + " 次 read() 返回 " + b
                        + "  → 转成字符是 '" + (char) b + "'");
            }
            System.out.println("第 " + (times + 1) + " 次 read() 返回 -1  → 循环结束");
        }

        System.out.println();

        // ============ 方式二 ============
        System.out.println("=== 方式二：read(buf) 一次一个数组（故意用长度 3 的桶）===");
        try (FileInputStream fis = new FileInputStream(f)) {
            byte[] buf = new byte[3];    // 一次最多舀 3 个字节
            int len;
            int times = 0;
            while ((len = fis.read(buf)) != -1) {
                times++;
                System.out.println("第 " + times + " 次 read(buf) 返回 len = " + len
                        + "  → 桶里的全部内容：" + new String(buf)
                        + "  → 只用前 " + len + " 个：" + new String(buf, 0, len));
            }
            System.out.println("第 " + (times + 1) + " 次 read(buf) 返回 -1  → 循环结束");
        }
    }
}
