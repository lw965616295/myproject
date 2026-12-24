package com.weil.thread;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * @Name: MyThreadPool
 * @Description: 自定义线程池
 * @Author: weil
 * @Date: 2026-12-24 14:19
 * @Version: 1.0
 */
public class MyThreadPool {
    // 默认线程数为2
    private static final int DEFAULT_THREAD_COUNT = 2;
    // 线程池大小
    private int poolCount = DEFAULT_THREAD_COUNT;
    // 阻塞队列保存任务
    private BlockingQueue<Runnable> taskQueue = new LinkedBlockingQueue<>();
    MyThreadPool() {
        // 初始化线程池
        initThreadPool();
    }

    MyThreadPool(int poolCount) {
        this.poolCount = poolCount;
        initThreadPool();
    }

    private void initThreadPool() {
        for (int i = 0; i < poolCount; i++) {
            // 创建线程
            MyThread myThread = new MyThread();
            myThread.setName("MyThread-" + i);
            myThread.start();
        }
    }

    // 提交任务
    public void submit(Runnable task) {
        // 加入队列等待执行
        taskQueue.add(task);
    }



    // 自定义线程
    private class MyThread extends Thread{
        @Override
        public void run() {
            while (true) {
                try {
                    // 从队列中获取任务，没有任务时阻塞等待
                    Runnable take = taskQueue.take();
                    // 执行任务
                    take.run();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
   }
