package com.weil.demo;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/**
 * @Name: FileDemo
 * @Description:
 * @Author: weil
 * @Date: 2026-12-03 17:53
 * @Version: 1.0
 */
public class FileDemo {
    public static void main(String[] args) throws IOException {
//        File file = new File("D:\\gg");
//        System.out.println(file.isDirectory());
//        System.out.println(file.isFile());
//        System.out.println(file.exists());
//        File f2 = new File("D:\\gg\\a.txt");
//        System.out.println(f2.getName());
//        // 大小单位字节
//        System.out.println(f2.length());

//        File f3 = new File("pic-game\\pom.xml");
//        System.out.println(f3.exists());
//        System.out.println(f3.getAbsoluteFile()); //E:\workspace\myproject\pic-game\pom.xml
//        System.out.println(f3.getPath()); //pic-game\pom.xml
//        System.out.println(f3.lastModified()); // 1786517496415 时间毫秒值

//        File f4 = new File("d:\\gg\\k.txt");
//        f4.createNewFile();

//        File f5 = new File("d:\\gg\\aa");
//        boolean b = f5.mkdir();
//        System.out.println(b);

//        File f6 = new File("d:\\gg\\aa\\cc\\dd");
//        boolean b = f6.mkdirs();
//        System.out.println(b);

//        File f6 = new File("d:\\gg");
//        File[] files = f6.listFiles();
//        for (File file : files) {
//            System.out.println(file.getName());
//        }

//        File[] files = File.listRoots();
//        System.out.println(Arrays.toString(files));

//        findMp4(new File("d://"));
//        deleteDir(new File("D:\\gg\\aa"));
        System.out.println(getDirSize(new File("d:\\gg")));
    }

    /**
     * 查找包含mp4的文件
     * @param f
     * @return: void
     * @author: weil
     * @date: 2026/12/7 11:13
     **/
    public static void findMp4(File f){
        File[] files = f.listFiles();
        if(files != null){
            for (File file : files) {
                if(file.isFile() && file.getName().endsWith(".mp4")){
                    System.out.println(file.getName());
                }else {
                    findMp4(file);
                }
            }
        }
    }

    /**
     * 删除自定文件夹
     * @param f
     * @return: void
     * @author: weil
     * @date: 2026/12/7 14:49
     **/
    public static void deleteDir(File f){
        // 先删除文件夹里的内容
        File[] files = f.listFiles();
        for (File file : files) {
            if(file.isFile()){
                file.delete();
            }else {
                deleteDir(file);
            }
        }
        // 再删除自己
        f.delete();
    }

    /**
     * 统计文件夹的大小
     * @param f
     * @return: long
     * @author: weil
     * @date: 2026/12/7 16:05
     **/
    public static long getDirSize(File f){
        long size = 0;
        File[] files = f.listFiles();
        for (File file : files) {
            if(file.isFile()){
                size += file.length();
            }else {
                size += getDirSize(file);
            }
        }
        return size;
    }
}
