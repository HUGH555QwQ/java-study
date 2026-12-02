package com.itheima.a02myFunction;

/*
 * 方法引用练习
 *
 * 用法：直接运行，看控制台输出；
 *      你的任务是按注释提示，把 lambda 改成方法引用。
 *      改完再运行一次，结果应该和现在完全一样。
 *
 * 四种形式：
 *      形式一  类名::静态方法      Integer::parseInt
 *      形式二  对象::实例方法      System.out::println
 *      形式三  类名::实例方法      String::length      (第一个参数变成调用者)
 *      形式四  类名::new           Student::new
 *
 * 答案在文件末尾的注释里，先自己写，再对照。
 * */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class A01_functionDemo1 {

    //练习用的实体类，先不用管它
    static class Student {
        private final String name;
        private final int age;

        public Student(String name) {
            this(name, 0);
        }

        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }

    public static void main(String[] args) {
        partA();
        partB();
        partC();
        partD();
    }

    //================================================================
    // A 组：把 lambda 改成方法引用（10 题）
    //================================================================
    private static void partA() {
        System.out.println("========== A 组：lambda -> 方法引用 ==========");

        //【1】提示：形式二（对象 :: 实例方法）
        Consumer<String> a1 = System.out::println;

        //【2】提示：形式四（类名 :: new）
        Supplier<List<String>> a2 = ArrayList<String>::new;

        //【3】提示：形式一（类名 :: 静态方法）
        Function<String, Integer> a3 = Integer::parseInt;

        //【4】提示：形式三（第一个参数变调用者）
        Function<String, Integer> a4 = String::length;

        //【5】提示：形式三
        Function<String, String> a5 = String::toUpperCase;

        //【6】提示：形式一
        BiFunction<Integer, Integer, Integer> a6 = Integer::compare;

        //【7】提示：形式三（两个参数 -> 第一个当调用者）
        Comparator<String> a7 = String::compareToIgnoreCase;

        //【8】提示：形式四（单参构造器）
        Function<String, Student> a8 = Student::new;

        //【9】提示：形式四（数组构造器）
        IntFunction<int[]> a9 = int[]::new;

        //【10】提示：Comparator.comparingInt 里那个 lambda
        List<Student> students = new ArrayList<>(Arrays.asList(
                new Student("小明", 19),
                new Student("小红", 17),
                new Student("小乐", 18)));
        Comparator<Student> a10 = Comparator.comparingInt(Student::getAge);

        //---- 下面是验证，不用改 ----
        System.out.print("1) ");
        a1.accept("这一行是 a1.accept 打印的");
        System.out.println("2) " + a2.get());
        System.out.println("3) " + a3.apply("123"));
        System.out.println("4) " + a4.apply("Java"));
        System.out.println("5) " + a5.apply("java"));
        System.out.println("6) " + a6.apply(3, 8));
        System.out.println("7) " + a7.compare("apple", "Banana"));
        System.out.println("8) " + a8.apply("小明").getName());
        System.out.println("9) 数组长度 = " + a9.apply(5).length);
        students.sort(a10);
        System.out.println("10) 按年龄排序 = " + students);
        System.out.println();
    }

    //================================================================
    // B 组：把方法引用还原成 lambda（5 题）
    //================================================================
    private static void partB() {
        System.out.println("========== B 组：方法引用 -> lambda ==========");

        //【11】写出它的 lambda 形式
        Function<String, String> b11 = String::trim;

        //【12】写出它的 lambda 形式
        Function<Integer, Integer> b12 = Math::abs;

        //【13】写出它的 lambda 形式
        Consumer<String> b13 = System.out::println;

        //【14】写出它的 lambda 形式（Student 有两个构造器，注意这里对的是哪个）
        BiFunction<String, Integer, Student> b14 = Student::new;

        //【15】写出它的 lambda 形式
        Comparator<String> b15 = String::compareTo;

        //---- 下面是验证，不用改 ----
        System.out.println("11) [" + b11.apply("  hi  ") + "]");
        System.out.println("12) " + b12.apply(-5));
        System.out.print("13) ");
        b13.accept("这一行是 b13.accept 打印的");
        System.out.println("14) " + b14.apply("小红", 17));
        System.out.println("15) " + b15.compare("a", "b"));
        System.out.println();
    }

    //================================================================
    // C 组：判断能不能改成方法引用（5 题）
    //================================================================
    private static void partC() {
        System.out.println("========== C 组：能不能转 ==========");

        //【16】TODO 写结论 不能
        Predicate<String> c16 = s -> s.length() > 3;


        //【17】TODO 写结论 不能
        Function<String, String> c17 = s -> s + "!";

        //【18】TODO 写结论  不能
        Consumer<Integer> c18 = x -> System.out.println(x * 2);

        //【19】TODO 写结论 不能
        BinaryOperator<Integer> c19 = (x, y) -> x > y ? x : y;

        //【20】TODO 写结论（小心这里的逗号是写死的）不能
        Function<String, String[]> c20 = s -> s.split(",");

        //---- 下面是验证，不用改 ----
        System.out.println("16) " + c16.test("Java"));
        System.out.println("17) " + c17.apply("hi"));
        System.out.print("18) ");
        c18.accept(21);
        System.out.println("19) " + c19.apply(3, 8));
        System.out.println("20) " + Arrays.toString(c20.apply("a,b,c")));
        System.out.println();
    }

    //================================================================
    // D 组：改错（下面 3 行故意写错，已放到注释里，取消注释会编译失败）
    //================================================================
    private static void partD() {
        System.out.println("========== D 组：改错 ==========");
        System.out.println("21) list.forEach(System.out.println());        <- 错在哪？");
        System.out.println("22) Supplier<Student> f = Student::new();       <- 错在哪？");
        System.out.println("23) Function<String,Integer> f = Integer::parseInt( );  <- 错在哪？");
        System.out.println("（把正确写法写在下面的注释里，或者直接改在代码上再编译）");
        System.out.println();

        //21 正确写法：
        System.out.println("21) list.forEach(System.out::println);");
        //22 正确写法：
        System.out.println("22) Supplier<Student> f = Student::new;");
        //23 正确写法：
        System.out.println("23) Function<String,Integer> f = Integer::parseInt;");
    }
}

/*
================================================================================
                                  参考答案
================================================================================

A 组
-------------------------------------------------------------------------------
 1. Consumer<String> a1 = System.out::println;
    形式二：调用者是已存在的对象 System.out，参数原样转发。

 2. Supplier<List<String>> a2 = ArrayList::new;
    形式四：Supplier 的 get() 无参 -> 无参构造器。

 3. Function<String, Integer> a3 = Integer::parseInt;
    形式一：静态方法用类名。

 4. Function<String, Integer> a4 = String::length;
    形式三：(s) -> s.length()，参数 s 变成调用者。

 5. Function<String, String> a5 = String::toUpperCase;

 6. BiFunction<Integer,Integer,Integer> a6 = Integer::compare;
    形式一：两个参数都是实参。

 7. Comparator<String> a7 = String::compareToIgnoreCase;
    形式三：(x,y) -> x.compareToIgnoreCase(y)，第一个参数当调用者。

 8. Function<String, Student> a8 = Student::new;
    形式四：对的是单参构造器 Student(String)。

 9. IntFunction<int[]> a9 = int[]::new;
    形式四：数组构造器引用，参数是长度。

10. Comparator<Student> a10 = Comparator.comparingInt(Student::getAge);
    形式三：s -> s.getAge()，s 变成调用者。


B 组
-------------------------------------------------------------------------------
11. String::trim          ->  s -> s.trim()
12. Math::abs             ->  x -> Math.abs(x)
13. System.out::println   ->  s -> System.out.println(s)
14. Student::new          ->  (name, age) -> new Student(name, age)
15. String::compareTo     ->  (a, b) -> a.compareTo(b)

第 14 题的关键：Student::new 到底对应哪个构造器，取决于左边函数式接口的签名。
    BiFunction<String,Integer,Student>  -> 双参构造器
    Function<String,Student>            -> 单参构造器


C 组
-------------------------------------------------------------------------------
16. Predicate<String> c16 = s -> s.length() > 3;        ❌ 不能转
    原因：方法体里多了一步"> 3"的比较，不是纯转发。

17. Function<String,String> c17 = s -> s + "!";         ❌ 不能转
    原因：字符串拼接是运算，不是调用某个现成方法。

18. Consumer<Integer> c18 = x -> System.out.println(x * 2);   ❌ 不能转
    原因：实参被加工过（x * 2）。
          若写成 x -> System.out.println(x) 就可以转成 System.out::println。

19. BinaryOperator<Integer> c19 = (x, y) -> x > y ? x : y;     ❌ 不能转
    原因：三元运算符不是方法调用。

20. Function<String,String[]> c20 = s -> s.split(",");  ❌ 不能转
    原因：方法引用不能"固化参数"。String::split 对应的是
          (s, regex) -> s.split(regex)，两个参数都要从外面来；
          而这里的 "," 是写死的常量，没地方放。
    想固化参数，只能继续写 lambda。


D 组 改错
-------------------------------------------------------------------------------
21. list.forEach(System.out.println());
    错因：方法引用不能带括号，也不能这样调用。
    正确：list.forEach(System.out::println);

22. Supplier<Student> f = Student::new();
    错因：
      (1) 构造器引用不能带括号，Student::new 后面不能有 ()；
      (2) Student 没有无参构造器，Supplier 需要 () -> new Student()。
    正确：BiFunction<String,Integer,Student> f = Student::new;
      或  Supplier<Student> f = () -> new Student("默认名", 0);

23. Function<String,Integer> f = Integer::parseInt( );
    错因：方法引用末尾不能加括号（哪怕括号里是空的）。
    正确：Function<String,Integer> f = Integer::parseInt;

================================================================================
记忆卡片
================================================================================
形式一  类名::静态方法      Integer::parseInt           s -> Integer.parseInt(s)
形式二  对象::实例方法      System.out::println         s -> System.out.println(s)
形式三  类名::实例方法      String::length              s -> s.length()
形式四  类名::new           Student::new                (a,b) -> new Student(a,b)

能转的三个条件：
  ① 方法体只有一个"方法调用"（没有运算、判断、拼接、多条语句）
  ② 参数能一一对上（不能把常量写死在里面）
  ③ 目标函数式接口签名，和那个方法的参数/返回值对得上

================================================================================
*/
