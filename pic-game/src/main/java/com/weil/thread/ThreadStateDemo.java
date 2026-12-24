package com.weil.thread;

/**
 * @Name: Demo
 * @Description:
 * @Author: weil
 * @Date: 2026-12-23 17:41
 * @Version: 1.0
 */
public class ThreadStateDemo {
    public static void main(String[] args) {

        Object lock = new Object();

        Thread t1 = new Thread(()->{
            Thread thread = Thread.currentThread();
            System.out.println("2.线程t1 运行中 状态：" + thread.getState());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("4.线程t1 睡醒 状态：" + thread.getState());
            synchronized (lock) {
                try {
                    lock.wait();
                    System.out.println("8.线程t1 唤起获得锁 状态：" + thread.getState());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        });
        System.out.println("1.线程t1 create 状态：" + t1.getState());
        t1.start();

        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("3.线程t1 sleep 状态：" + t1.getState());

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("5.线程t1 wait 状态：" + t1.getState());

        new Thread(() -> {
            synchronized (lock) {
                System.out.println("6.线程t2 获得锁 运行中 状态：" + Thread.currentThread().getState());
                lock.notify();
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("7.线程t1 被notify后 状态：" + t1.getState());

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("9.线程t1 结束 状态：" + t1.getState());
    }
}
