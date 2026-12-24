package com.weil.thread;

import com.weil.xx.Student;

import java.util.concurrent.*;

/**
 * @Name: ThreadDemo
 * @Description:
 * @Author: weil
 * @Date: 2026-12-19 16:14
 * @Version: 1.0
 */
public class ThreadDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // 创建线程方法1：继承Thread重新run方法
        // 创建自定义线程
//        MyThread t1 = new MyThread();
//        t1.setName("thread1");
//        // 启动线程
//        t1.start();
//        MyThread t2 = new MyThread();
//        t2.setName("thread2");
//        t2.start();

        // 创建线程方法2：定义类实现Runnable接口
        // 创建线程对象，想定义类对象作为参数传入
//        MyRun myRun = new MyRun();
//        Thread t1 = new Thread(myRun);
//        Thread t2 = new Thread(myRun);
//        t1.setName("thread1");
//        t2.setName("thread2");
//        t1.start();
//        t2.start();

        // 创建线程方法3：定义类实现Callable接口
//        MyCall myCall = new MyCall();
//        // 创建FutureTask作为返回值的管理对象
//        FutureTask<Integer> futureTask = new FutureTask<>(myCall);
//        new Thread(futureTask).start();
//        System.out.println(futureTask.get());

//        System.out.println(Thread.currentThread().getName());
//        Thread.sleep(1000L);

//        // 设置优先级
//        MyRun myRun = new MyRun();
//        Thread t1 = new Thread(myRun, "飞机");
//        Thread t2 = new Thread(myRun, "坦克");
//        t1.setPriority(1);
//        t2.setPriority(10);
//        t1.start();
//        t2.start();

        // 多线程卖票（同步代码块）
//        TicketRun ticketRun = new TicketRun();
//        Thread t1 = new Thread(ticketRun, "窗口1");
//        Thread t2 = new Thread(ticketRun, "窗口2");
//        t1.start();
//        t2.start();

        // 多线程卖票（手动加锁、释放锁）
//        TicketRun2 ticketRun2 = new TicketRun2();
//        Thread t1 = new Thread(ticketRun2, "窗口1");
//        Thread t2 = new Thread(ticketRun2, "窗口2");
//        t1.start();
//        t2.start();

        // 生产者消费者
//        Thread t1 = new Thread(new Producer());
//        Thread t2 = new Thread(new Consumer());
//        t1.start();
//        t2.start();

        // 线程池
//        ExecutorService pool1 = Executors.newFixedThreadPool(3);
//        pool1.submit(new MyRun());
//        pool1.submit(new MyRun());
//        pool1.submit(new MyRun());
//        pool1.submit(new MyRun());

        // 操作系统最大线程数
//        System.out.println(Runtime.getRuntime().availableProcessors());

        // 测试自定义线程池功能
        MyThreadPool myThreadPool = new MyThreadPool(3);
        for (int i = 0; i < 10; i++) {
            myThreadPool.submit(() -> {
                System.out.println(Thread.currentThread().getName() + "---执行任务");
            });
        }

    }

}
