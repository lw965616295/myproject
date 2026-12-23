package com.weil.thread;

/**
 * @Name: MyRun
 * @Description:
 * @Author: weil
 * @Date: 2026-12-20 14:38
 * @Version: 1.0
 */
public class MyRun implements Runnable{

    @Override
    public void run() {
        Thread t = Thread.currentThread();
        for (int i = 0; i < 100; i++) {
            System.out.println(t.getName() + "---" + i);
        }
    }
}
