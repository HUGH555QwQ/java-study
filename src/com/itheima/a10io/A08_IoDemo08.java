package com.itheima.a10io;

import java.io.FileReader;
import java.io.IOException;

public class A08_IoDemo08 {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt");
        char[] buffer = new char[2];
        int len;
        while ((len = fr.read(buffer)) != -1) System.out.print(new String(buffer,0,len));
        fr.close();
    }
}
