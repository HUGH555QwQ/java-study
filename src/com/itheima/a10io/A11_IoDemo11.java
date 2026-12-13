package com.itheima.a10io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class A11_IoDemo11 {
/*    利用异或逻辑进行文件加密的小练习*/
    public static void main(String[] args) throws IOException {
//        加密
//        FileInputStream fis = new FileInputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\TestPicture.jpg");
//        FileOutputStream fos = new FileOutputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\CplTestPicture.jpg");
//        int b;
//        while ((b = fis.read()) != -1)
//        {
//            fos.write(b^2);
//        }
//        fis.close();
//        fos.close();

//        解密
        FileInputStream fis = new FileInputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\CplTestPicture.jpg");
        FileOutputStream fos = new FileOutputStream("E:\\DevProjects\\HeiMa\\src\\com\\itheima\\a10io\\RecoverTestPicture.jpg");
        int b;
        while ((b = fis.read()) != -1)
        {
            fos.write(b^2);
        }
        fis.close();
        fos.close();
    }
}
