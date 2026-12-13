package com.itheima.a10io;

import java.io.*;
import java.util.Arrays;

public class A11_IoDemo11 {
    public static void main(String[] args) {
        try (
                FileReader fr = new FileReader("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\copy.txt")
        ) {
            char[] chars = new char[8192];
            int len;
            while((len = fr.read(chars)) != -1)
            {
                System.out.println(Arrays.toString(chars));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
