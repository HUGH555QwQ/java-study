package com.itheima.a10io;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class A06_IoDemo06 {
    public static void main(String[] args) throws UnsupportedEncodingException {
//        编码方法

        String context = "哈基米";
        byte[] byte1 = context.getBytes();
        System.out.println(Arrays.toString(byte1));

        byte[] byte2 = context.getBytes(StandardCharsets.UTF_8);
        System.out.println(Arrays.toString(byte2));
//        解码方法

        String str1 = new String(byte1);
        System.out.println(str1);

        System.out.println(new String(byte2,StandardCharsets.UTF_8));
    }
}
