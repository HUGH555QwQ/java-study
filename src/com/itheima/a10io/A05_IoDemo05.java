package com.itheima.a10io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class A05_IoDemo05 {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\a.txt");
        String s = Files.readString(path, StandardCharsets.UTF_8);
        System.out.println(s);
    }
}
