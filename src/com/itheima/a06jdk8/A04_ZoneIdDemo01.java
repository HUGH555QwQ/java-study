package com.itheima.a06jdk8;

import java.time.ZoneId;
import java.util.Set;

public class A04_ZoneIdDemo01 {
    public static void main(String[] args) {

        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(zoneIds.size());
        System.out.println(zoneIds);

        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println(zoneId);

        ZoneId zoneId1 = ZoneId.of("Asia/Taipei");
        System.out.println(zoneId1);

    }
}
