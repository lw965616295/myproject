package com.weil.demo;

import com.sun.org.apache.bcel.internal.generic.NEW;

import java.io.*;
import java.nio.charset.Charset;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * @Name: IoDemo
 * @Description:
 * @Author: weil
 * @Date: 2026-12-07 17:58
 * @Version: 1.0
 */
public class IoDemo {
    public static void main(String[] args) throws IOException {
//        FileOutputStream fos = new FileOutputStream("pic-game\\a.txt");
//        fos.write(97);
//        fos.close();
//        byte[] bytes = {97, 98, 99, 100, 101, 102};
//        fos.write(bytes);
//        fos.close();
//        fos.write(bytes, 1, 2);
//        fos.close();

//        FileInputStream fis = new FileInputStream("pic-game\\\\a.txt");
//        int read = fis.read();
//        System.out.println(read);
//        System.out.println(fis.read());
//        System.out.println(fis.read());
//        System.out.println(fis.read());
//        fis.close();

        // 循环读取
//        int b;
//        while ((b = fis.read())!=-1){
//            System.out.print((char)b);
//        }

        // 文件拷贝---一个字节一个字节循环读写（速度慢）
//        FileInputStream fis = new FileInputStream("pic-game\\a.txt");
//        FileOutputStream fos = new FileOutputStream("pic-game\\copy.txt");
//        int b;
//        while((b=fis.read())!=-1){
//            fos.write(b);
//        }
//        fos.close();
//        fis.close();

        // 循环的读写优化，一次读到字节数组里，再写
//        FileInputStream fis = new FileInputStream("pic-game\\a.txt");
//        FileOutputStream fos = new FileOutputStream("pic-game\\copy2.txt");
//        int len;
//        byte[] buf = new byte[2];
//        while((len = fis.read(buf))!=-1){
//            fos.write(buf, 0, len);
//        }
//        fos.close();
//        fis.close();

        // =======================================================
        // 字符流读
//        FileReader fr = new FileReader("pic-game\\a.txt");
//        int b;
//        // 底层也是一个字节一个字节读，但是遇到中文一次读3个字节，最后返回十进制数，可以通过强转成字符char
//        while ((b = fr.read()) != -1) {
//            System.out.println((char)b);
//        }
//        fr.close();

        // 字符流一次读一个字符数组的数据
//        FileReader fr = new FileReader("pic-game\\a.txt");
//        int len;
//        char[] buf = new char[2];
//        while ((len = fr.read(buf)) != -1) {
//            System.out.print(new String(buf, 0, len));
//        }
//        fr.close();

        // 字符输出流
//        FileWriter fw = new FileWriter("pic-game\\b.txt");
//        fw.write("a");
//        fw.write(49);
//        fw.write("你好");
//        fw.flush();
//        fw.write("吗");
//        fw.close();

        // 拷贝文件夹
//        File source = new File("D:\\Dict");
//        File dest = new File("D:\\Dict_copy");
//        copyDir(source, dest);

        // 缓冲流
//        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("a.txt"));
        // 转换流
//        InputStreamReader isr = new InputStreamReader(new FileInputStream("pic-game\\b.txt"));
        // 序列化流
//        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("pic-game\\b.txt"));
//        oos.writeObject(new String("Hello World!"));
        // 反序列化流
//        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("pic-game\\b.txt"));
//        Object o = ois.readObject();

        // 解压缩流解压
//        unzip(new File("D:\\门鬼修改版-威力加强版.zip"), new File("d:\\aa"));

        // 使用properties来保存键值对数据到文件
//        Properties prop = new Properties();
//        prop.put("aa", "12");
//        prop.put("李四", "13");
//        prop.put("王五", "14");
//        FileOutputStream out = new FileOutputStream("pic-game\\aa.properties");
//        prop.store(out, "test");
//        out.close();

        // 使用properties来读取键值对数据
//        Properties prop = new Properties();
//        FileInputStream in = new FileInputStream("pic-game\\aa.properties");
//        prop.load(in);
//        System.out.println(prop);
//        in.close();
    }

    /**
     * 解压
     * @param srcFile
     * @param destDir
     * @return: void
     * @author: weil
     * @date: 2026/12/16 16:56
     **/
    private static void unzip(File srcFile, File destDir) throws IOException {
        if(!destDir.exists()){
            destDir.mkdirs();
        }
        // 获取解压缩流，window默认中文使用GBK编码
        ZipInputStream zis = new ZipInputStream(new FileInputStream(srcFile), Charset.forName("GBK"));
        ZipEntry zipEntry;
        byte[] buffer = new byte[1024*1024];
        int len;
        while((zipEntry=zis.getNextEntry())!=null){
            if(zipEntry.isDirectory()){
                // 文件夹创建
                new File(destDir, zipEntry.getName()).mkdirs();
            }else {
                // 文件拷贝
                FileOutputStream fos = new FileOutputStream(new File(destDir, zipEntry.getName()));
                while((len=zis.read(buffer))!=-1){
                    fos.write(buffer, 0, len);
                }
                fos.close();
                // 压缩包中的一个文件处理完毕
                zis.closeEntry();
            }
        }
        // 关闭解压缩流
        zis.close();
    }

    /**
     * 拷贝文件夹
     *
     * @param source 源文件夹
     * @param dest   目标文件夹
     * @return: void
     * @author: weil
     * @date: 2026/12/10 19:23
     **/
    private static void copyDir(File source, File dest) throws IOException {
        // 创建多层级目录，通过返回值true,false确定是否创建成功，存在该目录返回false
        // 确保目标目录存在，不存在就创建
        dest.mkdirs();
        File[] files = source.listFiles();
        for (File file : files) {
            if (file.isFile()) {
                // 是文件，进行拷贝
                FileInputStream fis = new FileInputStream(file);
                FileOutputStream fos = new FileOutputStream(new File(dest, file.getName()));
                byte[] buf = new byte[5 * 1024 * 1024];
                int len;
                while ((len = fis.read(buf)) != -1) {
                    fos.write(buf, 0, len);
                }
                fos.close();
                fis.close();
            } else {
                // 是文件夹，进行递归
                copyDir(file, new File(dest, file.getName()));
            }
        }
    }
}
