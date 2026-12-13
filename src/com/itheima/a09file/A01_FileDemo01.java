package com.itheima.a09file;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;

/**
 * File 练习
 * <p>
 * 用法：直接运行，先自己写答案，再对照运行结果。
 * A 组是"预测输出"，B 组是"改错"，C 组是"补全代码"。
 * 答案在文件末尾的注释里。
 * <p>
 * 程序会在当前项目根目录下建一个 file-practice 文件夹当练习场地，
 * 每次运行都会清空重建，不会碰你其他的文件。
 */
public class A01_FileDemo01 {

    /** 练习场地 */
    static final File ROOT = new File("file-practice");

    public static void main(String[] args) throws IOException {
        prepare();
        partA();
        partB();
        partC();
        System.out.println();
        System.out.println("练习结束。file-practice 目录仍在项目根目录下，可自行查看或删除。");
    }

    // ================================================================
    // 准备场地
    // ================================================================
    private static void prepare() throws IOException {
        deleteAll(ROOT);
        ROOT.mkdirs();

        File data = new File(ROOT, "data");
        data.mkdirs();
        new File(data, "a.txt").createNewFile();
        new File(data, "b.java").createNewFile();
        new File(data, "c.java").createNewFile();

        File sub = new File(data, "sub");
        sub.mkdirs();
        new File(sub, "d.txt").createNewFile();
        new File(sub, "e.java").createNewFile();

        new File(ROOT, "empty").mkdirs();

        System.out.println("【场地准备完成】file-practice 目录结构：");
        printTree(ROOT, "  ");
        System.out.println();
    }

    // ================================================================
    // A 组：预测输出（6 题）
    // ================================================================
    private static void partA() throws IOException {
        System.out.println("========== A 组：预测输出 ==========");

        // 【1】new File 会不会在磁盘上创建文件？
        File f1 = new File(ROOT, "new-file.txt");
        System.out.println("1) new 完之后 exists()  = " + f1.exists());
        System.out.println("   createNewFile()      = " + f1.createNewFile());
        System.out.println("   创建之后 exists()    = " + f1.exists());

        // 【2】mkdir 和 mkdirs 的区别
        File deep = new File(ROOT, "x/y/z");
        System.out.println("2) mkdir()  = " + deep.mkdir() + "  （父目录 x/y 不存在）");
        System.out.println("   mkdirs() = " + deep.mkdirs());

        // 【3】三个"获取路径"的方法分别返回什么
        File f3 = new File("file-practice/data/a.txt");
        System.out.println("3) getName()         = " + f3.getName());
        System.out.println("   getPath()         = " + f3.getPath());
        System.out.println("   getAbsolutePath() = " + f3.getAbsolutePath());

        // 【4】length() 对目录有意义吗
        File emptyFile = new File(ROOT, "data/a.txt");
        System.out.println("4) 空文件 length() = " + emptyFile.length());
        System.out.println("   目录   length() = " + new File(ROOT, "data").length());

        // 【5】listFiles() 在两种情况下分别返回什么
        File notExist = new File(ROOT, "不存在的目录");
        File emptyDir = new File(ROOT, "empty");
        System.out.println("5) 不存在目录 listFiles()   = " + notExist.listFiles());
        System.out.println("   空目录   listFiles().length = " + emptyDir.listFiles().length);

        // 【6】相对路径是相对于谁
        File relative = new File("file-practice/data/a.txt");
        System.out.println("6) 相对路径的绝对位置 = " + relative.getAbsolutePath());
    }

    // ================================================================
    // B 组：改错（3 题）
    // 下面三段都能编译、都能跑，但写法有问题。找出问题并改正。
    // ================================================================
    private static void partB() throws IOException {
        System.out.println("========== B 组：改错 ==========");

        // 【7】想把整个 file-practice 删掉，这样写行不行？
        System.out.println("7) ROOT.delete() = " + ROOT.delete() + "  （ROOT 里面还有东西）");

        // 【8】没判空就直接用 listFiles() 的结果
        File missing = new File(ROOT, "not-exist");
        File[] arr = missing.listFiles();
        System.out.println("8) 没判空就取长度：");
        try {
            System.out.println("   arr.length = " + arr.length + "  → 能拿到吗？");
        } catch (NullPointerException e) {
            System.out.println("   抛出 NullPointerException！listFiles() 对不存在的路径返回 null");
        }

        // 【9】删除文件后没有检查返回值
        File tmp = new File(ROOT, "tmpdir");
        tmp.mkdirs();
        new File(tmp, "inside.txt").createNewFile();
        if(!tmp.delete()) {
            System.out.println("删除失败,目录可能非空：" + tmp.getAbsolutePath());
        } else {
            System.out.println("9) 删除非空目录 tmpdir 后 exists() = " + tmp.exists()
                    + "  （delete 返回 false，代码管了）");
        }
    }

    // ================================================================
    // C 组：补全代码（3 题）
    // ================================================================
    private static void partC() {
        System.out.println("========== C 组：补全 ==========");
        File data = new File(ROOT, "data");

        // 【10】统计 data 目录下（含所有子目录）以 .java 结尾的文件个数
        System.out.println("10) .java 文件个数 = " + countBySuffix(data, ".java") + "  （应为 3）");

        // 【11】统计 data 目录下（含所有子目录）的文件总数
        System.out.println("11) 文件总数 = " + countAllFiles(data) + "  （应为 5）");

        // 【12】用 FileFilter 列出 data 目录下直接子项里的 .txt 文件
        System.out.println("12) data 下的 .txt 文件：");
        listTxt(data);
    }

    // ---------------- C 组要你实现的三个方法 ----------------

    /** 【10】递归统计指定后缀的文件个数 */
    private static int countBySuffix(File dir, String suffix) {
        // TODO
        int count = 0;
        File[] files = dir.listFiles();
        for (File file : files) {
            if(file.isDirectory()) {
                count += countBySuffix(file, ".java");
            } else if(file.getName().endsWith(".java")) {
                count ++;
            }
        }
        return count;
    }

    /** 【11】递归统计目录下的文件总数（不含目录本身） */
    private static int countAllFiles(File dir) {
        // TODO
        int count = 0;
        for (File f : dir.listFiles()) {
            if(f.isDirectory()) {
                count+=countAllFiles(f);
            } else count++;
        }
        return count;
    }

    /** 【12】用 FileFilter 列出目录下直接子项中的 .txt 文件 */
    private static void listTxt(File dir) {
        // TODO 提示：dir.listFiles(new FileFilter() { ... }) 或 lambda
        File[] files = dir.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile() && pathname.getName().endsWith(".txt");
            }
        });
        if(files == null) return;
        for (File f : files) {
            System.out.println(f.getName());
        }
    }

    // ================================================================
    // 工具方法（已实现，不用改）
    // ================================================================

    /** 递归删除（B 组第 7 题要的就是这个思路） */
    private static void deleteAll(File f) {
        if (!f.exists()) return;
        File[] fs = f.listFiles();
        if (fs != null) {
            for (File child : fs) {
                deleteAll(child);
            }
        }
        f.delete();
    }

    /** 打印目录树 */
    private static void printTree(File dir, String indent) {
        File[] fs = dir.listFiles();
        if (fs == null) return;
        for (File f : fs) {
            System.out.println(indent + (f.isDirectory() ? "[目录] " : "[文件] ") + f.getName());
            if (f.isDirectory()) {
                printTree(f, indent + "    ");
            }
        }
    }
}

/*
================================================================================
                                  参考答案
================================================================================

【场地结构】
  [目录] data
      [文件] a.txt
      [文件] b.java
      [文件] c.java
      [目录] sub
          [文件] d.txt
          [文件] e.java
  [目录] empty
  （listFiles 返回的顺序依赖文件系统，不同机器可能不同）


A 组
-------------------------------------------------------------------------------
1. false / true / true
   new File(...) 只是在内存里造了一个"路径对象"，磁盘上什么都没有。
   直到调用 createNewFile() 才真正创建文件。
   （第一次 true 表示创建成功；对已存在的文件再调用返回 false，不报错。）

2. false / true
   mkdir() 只能建一级，父目录 x/y 不存在 → 失败，返回 false。
   mkdirs() 会把沿途所有不存在的父目录都建出来 → true。

3. a.txt / file-practice\data\a.txt / E:\DevProjects\HeiMa\file-practice\data\a.txt
   · getName() ：只返回文件名（含后缀）
   · getPath() ：返回你构造时写的路径，分隔符被统一成 Windows 的 \
   · getAbsolutePath()：补全成从盘符开始的完整路径

4. 0 / 目录的 length 是平台相关的值（常为 0 或 4096），没有意义
   length() 只对"文件"有意义，表示字节数。目录不要用它。

5. null / 0
   · 路径不存在 → listFiles() 返回 null
   · 目录存在但为空 → 返回长度为 0 的数组
   这两个完全不同：null 不能取 length，否则 NPE。

6. E:\DevProjects\HeiMa\file-practice\data\a.txt
   相对路径是相对于"工作目录"（working directory）。
   在 IDEA 里运行程序，工作目录默认是**项目根目录**（HeiMa），
   所以 "file-practice/..." 实际指向 E:\DevProjects\HeiMa\file-practice\...
   ⚠️ 用命令行在别的目录启动，这个相对路径就会指向别处。


B 组
-------------------------------------------------------------------------------
7. 问题：delete() 删目录时，要求目录必须是**空的**。
   ROOT 里还有 data、empty、new-file.txt 等，所以返回 false，删不掉。
   而且它只是静默返回 false，不会抛异常，很容易被忽略。

   改正：递归删除，从最里层往外删。
        private static void deleteAll(File f) {
            if (!f.exists()) return;
            File[] fs = f.listFiles();
            if (fs != null) {
                for (File child : fs) deleteAll(child);
            }
            f.delete();
        }
   这正是文件下方 deleteAll() 的实现。

8. 问题：listFiles() 对**不存在的路径**返回 null，直接 .length 会 NPE。
   改正：
        File[] arr = missing.listFiles();
        if (arr != null) {
            System.out.println("长度 = " + arr.length);
        } else {
            System.out.println("目录不存在");
        }
   规则：**凡是 listFiles() 的结果，用之前一律判空。**

9. 问题：delete() 返回 boolean，表示"删没删成功"。
   非空目录删不掉会返回 false，但代码没检查，误以为删成功了。
   改正：
        if (!tmp.delete()) {
            System.out.println("删除失败，目录可能非空：" + tmp.getAbsolutePath());
        }
   规则：delete() 的返回值必须检查，尤其是删目录时。


C 组
-------------------------------------------------------------------------------
10. 参考实现：
    private static int countBySuffix(File dir, String suffix) {
        int count = 0;
        File[] fs = dir.listFiles();
        if (fs == null) return 0;
        for (File f : fs) {
            if (f.isDirectory()) {
                count += countBySuffix(f, suffix);      // 递归子目录
            } else if (f.getName().endsWith(suffix)) {
                count++;
            }
        }
        return count;
    }
    结果：b.java、c.java、sub/e.java → 3

11. 参考实现：
    private static int countAllFiles(File dir) {
        int count = 0;
        File[] fs = dir.listFiles();
        if (fs == null) return 0;
        for (File f : fs) {
            if (f.isDirectory()) count += countAllFiles(f);
            else count++;
        }
        return count;
    }
    结果：a.txt、b.java、c.java、d.txt、e.java → 5

12. 参考实现（匿名内部类写法）：
    private static void listTxt(File dir) {
        File[] files = dir.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile() && pathname.getName().endsWith(".txt");
            }
        });
        if (files == null) return;
        for (File f : files) System.out.println("    " + f.getName());
    }

    也可以写成 lambda（FileFilter 是函数式接口）：
    File[] files = dir.listFiles(f -> f.isFile() && f.getName().endsWith(".txt"));

    结果：a.txt
    注意：只列 data 的直接子项，sub 里的 d.txt 不会被列出——
          因为 listFiles 只扫一层，要递归得自己写。


================================================================================
考点小结
================================================================================
· new File() 不创建任何东西，只是路径对象
· mkdir 建一级，mkdirs 建多级
· createNewFile 要求父目录已存在，文件已存在返回 false
· delete 删目录要求目录为空，返回 boolean 必须检查
· listFiles 路径不存在返回 null，目录为空返回长度 0 的数组
· length() 只对文件有意义
· 相对路径相对于"工作目录"，IDEA 里就是项目根
· 递归三要素：出口（!exists / listFiles==null）、拆解（遍历子项）、回归（删自己/累加）
· FileFilter 是函数式接口，可写匿名内部类，也可写 lambda
================================================================================
*/
