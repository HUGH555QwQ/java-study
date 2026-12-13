package com.itheima.a10io;

import java.io.FileInputStream;
import java.io.IOException;
/*
*
        File file = new File("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt");

        byte[] buffer = new byte[8192];
        int len;

        try (FileInputStream fis = new FileInputStream(file)) {

            while ((len = fis.read(buffer)) != -1) {
                System.out.write(buffer, 0, len);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
*
* */


public class A04_IoDemo04 {

    public static void main(String[] args) {
        int len;
        byte[] buf = new byte[8192];

        try(FileInputStream fis = new FileInputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt")) {
            fis.readAllBytes();
            while (( len = fis.read(buf)) != -1)
            {
                System.out.write(buf,0,len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
