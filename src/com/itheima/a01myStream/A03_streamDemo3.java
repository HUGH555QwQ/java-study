package com.itheima.a01myStream;

import java.util.Arrays;

public class A03_streamDemo3 {
    public static void main(String[] args) {
//        数组（是使用Arrays工具类的）
        int[] arr = {1,2,3,4,5,6,7,8};

        Arrays.stream(arr).forEach(x -> System.out.println(x));
    }
}
