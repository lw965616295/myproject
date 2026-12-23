package com.weil.thread;

/**
 * @Name: MyThread
 * @Description: 创建自定义线程，重新run方法
 * @Author: weil
 * @Date: 2026-12-19 16:18
 * @Version: 1.0
 */
public class MyThread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(getName() + " " + i);
        }
    }
}
