package com.itheima.a10io;

import java.io.FileWriter;
import java.io.IOException;

public class A09_IoDemo09 {
    public static void main(String[] args) throws IOException {
        /*
        * FileWriter
        *
        * */
        FileWriter fw = new FileWriter("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a0.txt",true);

        fw.write("\r\nwm星球",0,4);

        fw.close();
    }
}
