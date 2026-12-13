package com.itheima.a08exception;

/**
 * 异常练习
 * <p>
 * 用法：直接运行，先自己写答案，再对照运行结果。
 * A 组是"预测输出"，B 组是"改错"，C 组是"补全代码"。
 * 答案在文件末尾的注释里。
 */
public class A01_ExceptionDemo01 {

    public static void main(String[] args) {
        System.out.println("========== A 组：预测输出 ==========");
        a1();
        a2();
        a3();
        a4();
        a5();
        a6();

        System.out.println();
        System.out.println("========== B 组：改错 ==========");
        b7();
        b8();
        b9();

        System.out.println();
        System.out.println("========== C 组：补全 ==========");
        c10();
        c11();
    }

    // ================================================================
    // A 组：预测输出（6 题）
    // ================================================================

    // 【1】会打印几行？分别是什么？
    private static void a1() {
        System.out.println("--- 1 ---");
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("捕获到除零异常");
        } finally {
            System.out.println("finally 执行");
        }
    }

    // 【2】打印 NPE 还是 Exception？为什么？
    private static void a2() {
        System.out.println("--- 2 ---");
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("NPE");
        } catch (Exception e) {
            System.out.println("Exception");
        }
    }

    // 【3】finally 和 return 谁先执行？
    private static void a3() {
        System.out.println("--- 3 ---");
        System.out.println("返回值 = " + f3());
    }

    private static int f3() {
        try {
            return 1;
        } finally {
            System.out.println("finally 先执行");
        }
    }

    // 【4】返回值是 1 还是 2？
    private static void a4() {
        System.out.println("--- 4 ---");
        System.out.println("返回值 = " + f4());
    }

    @SuppressWarnings("finally")
    private static int f4() {
        try {
            return 1;
        } finally {
            return 2;
        }
    }

    // 【5】内层 finally 和 外层 catch 谁先执行？
    private static void a5() {
        System.out.println("--- 5 ---");
        try {
            try {
                throw new RuntimeException("内层异常");
            } finally {
                System.out.println("内层 finally");
            }
        } catch (RuntimeException e) {
            System.out.println("外层捕获：" + e.getMessage());
        }
    }

    // 【6】"这行会被执行吗"会打印吗？
    private static void a6() {
        System.out.println("--- 6 ---");
        try {
            int[] arr = new int[3];
            arr[5] = 1;
            System.out.println("这行会被执行吗？");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组越界");
        }
        System.out.println("程序继续执行");
    }

    // ================================================================
    // B 组：改错（3 题）
    // 下面三段代码都能编译、都能跑，但写法有问题。找出问题并改正。
    // ================================================================

    // 【7】这段代码"吞"掉了异常，运行时出错了你根本不知道。
    //      改法：至少打印一次异常信息。
    private static void b7() {
        System.out.println("--- 7 ---");
        try {
            int[] arr = new int[1];
            arr[0] = Integer.parseInt("abc");   // NumberFormatException
        } catch (Exception e) {
            // TODO 这里什么都没做 —— 问题就在这
            e.printStackTrace();
        }
        System.out.println("7) 异常被吞掉了，程序若无其事地继续跑");
    }

    // 【8】返回值不对，而且异常会被吞掉。为什么？
    private static void b8() {
        System.out.println("--- 8 ---");
        System.out.println("8) 返回值 = " + f8() + "（期望是 1）");
    }

    @SuppressWarnings("finally")
    private static int f8() {
        try {
            return 1;
        } finally {
//            return 2;      // TODO 这一行有什么问题？
            System.out.println("finally 只用来做清理（关流、释放资源），不要用来控制返回值。");
        }
    }

    // 【9】自定义异常里少了点什么，导致 e.getMessage() 拿不到内容。
    private static void b9() {
        System.out.println("--- 9 ---");
        try {
            throw new MyException("余额不足");
        } catch (MyException e) {
            System.out.println("9) getMessage() = " + e.getMessage() + "（期望是「余额不足」）");
        }
    }

    static class MyException extends RuntimeException {
        public MyException(String message) {
            super(message);
            // TODO 缺了哪一句？
        }
    }

    // ================================================================
    // C 组：补全代码（2 题）
    // ================================================================

    // 【10】补全 checkAge：
    //      age < 0   -> 抛 IllegalArgumentException("年龄不能为负数")
    //      age > 150 -> 抛 IllegalArgumentException("年龄不能超过150")
    //      正常      -> 打印 "年龄合法：" + age
    //      要求：在 main 流程里用 try-catch 捕获并打印异常信息。
    private static void c10() {
        System.out.println("--- 10 ---");
        checkAge(-1);
        checkAge(200);
        checkAge(18);
    }

    private static void checkAge(int age) {
        // TODO
        try {
            if(age < 0) throw new IllegalArgumentException("年龄不能为负数");
            if(age > 150) throw new IllegalArgumentException("年龄不能超过150");
            System.out.println("年龄合法：" + age);
        } catch (IllegalArgumentException e) {
            System.out.println("校验失败：" + e.getMessage());
        }
    }

    // 【11】补全 safeDivide：
    //      除数为 0 时捕获异常并返回 -1（不要让程序崩）
    //      正常时返回 a / b
    private static void c11() {
        System.out.println("--- 11 ---");
        System.out.println("11) 10 / 0 = " + safeDivide(10, 0) + "（应为 -1）");
        System.out.println("    10 / 2 = " + safeDivide(10, 2) + "（应为 5）");
    }

    private static int safeDivide(int a, int b) {
        // TODO
        try {
            return b / a;
        } catch (ArithmeticException e) {
            return -1;
        }
    }
}

/*
================================================================================
                                  参考答案
================================================================================

A 组
-------------------------------------------------------------------------------
1. 打印两行：
   捕获到除零异常
   finally 执行
   注意：`System.out.println(10 / 0);` 这一句本身不会打印任何东西，
   因为它在求值阶段就抛异常了，println 根本没被调用。

2. NPE
   catch 从上往下匹配，NullPointerException 先被第一个 catch 接住。
   如果把 catch(Exception) 写在前面，后面的 catch(NullPointerException)
   会编译报错："已经被捕获" —— 子类异常必须写在父类前面。

3. 先打印 "finally 先执行"，再打印 "返回值 = 1"。
   finally 在 return 真正返回之前执行。

4. 2
   finally 里的 return 会覆盖 try 里的 return。
   ⚠️ 如果 try 里抛了异常，finally 里的 return 还会把异常吞掉。
   所以：finally 里永远不要写 return。

5. 内层 finally
   外层捕获：内层异常
   finally 先于异常向外传播执行。

6. 打印：
   数组越界
   程序继续执行
   "这行会被执行吗？"不会打印 —— 异常之后、catch 之前的代码不会执行。
   但 catch 之后的代码会继续执行，程序不会崩。


B 组
-------------------------------------------------------------------------------
7. 问题：catch 块是空的，异常被静默吞掉。线上出问题完全无从排查。
   改正（任选其一）：
        } catch (Exception e) {
            e.printStackTrace();                 // 至少打到控制台
        }
   或：
        } catch (Exception e) {
            System.out.println("解析失败：" + e.getMessage());
        }
   原则：catch 里不能"什么都不做"，哪怕加一行日志。

8. 问题：finally 里 return 2 覆盖了 try 里 return 1。
   改正：把 finally 里的 return 删掉。
        private static int f8() {
            try {
                return 1;
            } finally {
                System.out.println("清理工作放这里");
            }
        }
   finally 只用来做清理（关流、释放资源），不要用来控制返回值。

9. 问题：构造器没有调用 super(message)，message 没有被传给父类。
   改正：
        static class MyException extends RuntimeException {
            public MyException(String message) {
                super(message);          // ← 缺的就是这一句
            }
        }
   不写 super(message) 时，getMessage() 返回 null，异常信息全丢了。


C 组
-------------------------------------------------------------------------------
10. 参考实现：

    private static void checkAge(int age) {
        try {
            if (age < 0) {
                throw new IllegalArgumentException("年龄不能为负数");
            }
            if (age > 150) {
                throw new IllegalArgumentException("年龄不能超过150");
            }
            System.out.println("年龄合法：" + age);
        } catch (IllegalArgumentException e) {
            System.out.println("校验失败：" + e.getMessage());
        }
    }

    输出：
       校验失败：年龄不能为负数
       校验失败：年龄不能超过150
       年龄合法：18

11. 参考实现：

    private static int safeDivide(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            return -1;
        }
    }

    输出：
       11) 10 / 0 = -1（应为 -1）
           10 / 2 = 5（应为 5）

    变体：也可以先判断 if (b == 0) return -1; ——
    这叫"防御式编程"，性能更好，但捕获异常的方式更通用
    （比如 b 是外部传进来的、你无法预先判断所有非法情况时）。


================================================================================
考点小结
================================================================================
· catch 顺序：子类异常在前，父类在后，否则编译报错
· finally 一定执行（除 System.exit），且在 return 之前执行
· finally 里不要写 return（覆盖返回值 + 吞异常）
· catch 块不能为空（吞异常是最坏的习惯）
· 自定义异常必须 super(message)，否则 getMessage() 为 null
· 异常一旦抛出，从抛出点到 catch 之间的代码全部跳过
· try 内可以嵌套 try，内层 finally 先于外层 catch 执行
================================================================================
*/
