package com.itheima.a10io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class A10_IoDemo10 {

    public static void main(String[] args){
        /*
        * 综合练习1 拷贝
        *
        * （字节流：适合拷贝任意类型的文件）
        *
        * （字符流：适合读取纯文本文件中的数据，往纯文本文件中写入数据）
        *
        *
        * */

        try (
            FileInputStream fis = new FileInputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt");
            FileOutputStream fos = new FileOutputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\copy.txt")
        ) {
            byte[] buf = new byte[8192];
            int len;
            while(( len = fis.read(buf)) != -1)
            {
                fos.write(buf,0,len);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
