package com.itheima.a06jdk8;

import java.util.Calendar;
import java.util.Date;

public class A03_CalendarDemo {
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();
        System.out.println(calendar);

        Date date = new Date(0L);

        calendar.setTime(date);
        System.out.println(calendar);

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1;
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        String week = getWeek(calendar.get(Calendar.DAY_OF_WEEK));
        System.out.println("今天是"+ year +"年" + month +"月"+ day +"日" + week);

        calendar.set(Calendar.YEAR, 2000);
        year = calendar.get(Calendar.YEAR);

        System.out.println("今天是"+ year +"年" + month +"月"+ day +"日" + week);
    }

    public static String getWeek(int num)
    {
        String []table = {"","星期天","星期一","星期二","星期三","星期四","星期五","星期六"};
        return table[num];
    }

}
