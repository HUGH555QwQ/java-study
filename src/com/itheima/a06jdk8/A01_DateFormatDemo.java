package com.itheima.a06jdk8;

import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;

public class A01_DateFormatDemo {
    public static void main(String[] args) throws ParseException {
        String string = "2000-11-11";
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf1.parse(string);

        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy年MM月dd日");
        String res = sdf2.format(date);
        System.out.println("res = " + res);
    }
}
