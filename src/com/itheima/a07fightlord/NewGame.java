package com.itheima.a07fightlord;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;

public class NewGame {

    //    1.准备牌
    //    1.1pokes中存牌和价值
    static LinkedList<String> pokes = new LinkedList<>();

    static {
//        初始化扑克牌
        String[] suits = {"♠", "♥", "♣", "♦"};
        String[] ranks = {"3","4","5","6","7","8","9","10","J","Q","K","A","2"};
        for (String rank : ranks) {
            for (String suit : suits) {
                pokes.add(suit + rank);
            }
        }
        pokes.add("大王");
        pokes.add("小王");

    }

    public NewGame () {
//        2.打乱
        Collections.shuffle(pokes);

//        3.发牌
//         将牌分为地主牌和三张牌
        LinkedList<String> lord = new LinkedList<>();
        LinkedList<String> player1 = new LinkedList<>();
        LinkedList<String> player2 = new LinkedList<>();
        LinkedList<String> player3 = new LinkedList<>();

        for (int i = 0; i < pokes.size(); i++) {
            String poke = pokes.get(i);
//            前三张，给地主牌
            if (i <= 2) {
                lord.add(poke);
                continue;
            }
            if (i % 3 == 0) {
                player1.add(poke);
            } else if (i % 3 == 1) {
                player2.add(poke);
            } else {
                player3.add(poke);
            }
        }

//            4.排序
//        4.1按照价值来排序
        sortPokes(lord);
        sortPokes(player1);
        sortPokes(player2);
        sortPokes(player3);


//        5.看牌
        view(lord, "地主牌");
        view(player1, "玩家一");
        view(player2, "玩家二");
        view(player3, "玩家三");
    }

//    获得当前传入的扑克牌的价值的方法
    private int getValue(String poke){
//        特判
        if(poke.equals("小王")) return 100;
        if(poke.equals("大王")) return 101;


        //        初始化扑克牌的价值
        HashMap<String, Integer> valuePokes = new HashMap<>();
        valuePokes.put("J",11);
        valuePokes.put("Q",12);
        valuePokes.put("K",13);
        valuePokes.put("A",14);
        valuePokes.put("2",15);

        String num = poke.substring(1);
        if(valuePokes.containsKey(num)) {
            return valuePokes.get(num);
        } else {
            return Integer.parseInt(num);
        }
    }


//    排序方法：
//    参数：存手牌值的链表
//    无返回值，直接对链表操作
    private void sortPokes(LinkedList<String> player)
    {
        player.sort(( o1, o2) -> {
//                先获取价值和花色
                char suit1 = o1.charAt(0);
                int value1 = getValue(o1);
                char suit2 = o2.charAt(0);
                int value2 = getValue(o2);
//                比较价值大小
                if(value1!=value2) return value1-value2;
//                再比较花色
                return suit1-suit2;
            }
        );
    }


//    看牌方法：
//    参数：存手牌值的链表，玩家名字（/地主牌）
//    无返回值，输出当前手牌
    private void view(LinkedList<String> player, String name) {
        System.out.print(name+ '：');
        for (String s : player) {
            System.out.print(s+ ' ');
        }
        System.out.println();
    }
}
