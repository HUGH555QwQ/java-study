package com.itheima.a03map;

import java.util.Comparator;
import java.util.TreeMap;

public class A08_TreeMapDemo02 {
    public static void main(String[] args) {
        TreeMap<Student, String> tm = new TreeMap<>();
        Student s1 = new Student("Alice", 22);
        Student s2 = new Student("Emily", 20);
        Student s3 = new Student("James", 19);


        tm.put(s1, "UK");
        tm.put(s2, "USA");
        tm.put(s3, "UFO");

        System.out.println(tm);
    }
}
