package com.itheima.a10io;
import java.io.FileReader;
import java.io.IOException;

public class A07_IoDemo07 {
    public static void main(String[] args) throws IOException {
//      字符输入流  FileReader

        FileReader fr = new FileReader("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt");
        int tmp;
        while((tmp = fr.read()) != -1) {
            System.out.print((char)tmp);
        }
        fr.close();
    }
}
