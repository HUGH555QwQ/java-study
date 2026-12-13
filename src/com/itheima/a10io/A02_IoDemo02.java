package com.itheima.a10io;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class A02_IoDemo02 {
    public static void main(String[] args) throws IOException {
//        换行
//        续写
//        new 字节输出流时，第二个参数是追加写入开关，默认是false

        FileOutputStream fos = new FileOutputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt",true);
        String str1 = "Hello World!";
        byte[] strBytes1 = str1.getBytes();
        fos.write(strBytes1);

//        换行
        fos.write("\r\n".getBytes());


        String str2 = "666";
        byte[] strBytes2 = str2.getBytes(StandardCharsets.UTF_8);
        fos.write(strBytes2);

        fos.close();

    }
}
