package com.itheima.a06jdk8;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class A02_CompareDateDemo {
    public static void main(String[] args) throws ParseException {
        //1.定义字符串的三个时间
        String startStr = "2023-11-11 0:0:0";
        String endStr = "2023-11-11 0:10:0";
        String orderStr = "2023-11-11 0:1:0";
    //2.解析上面的三个时间，得到date对象
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date startDate = sdf.parse(startStr);
        Date endDate = sdf.parse(endStr);
        Date orderDate = sdf.parse(orderStr);
    //3.得到三个date的毫秒值
        long startTime = startDate.getTime();
        long endTime = endDate.getTime();
        long orderTime = orderDate.getTime();
    //    4.判断
        System.out.println(orderTime > startTime && orderTime < endTime);
    }
}

