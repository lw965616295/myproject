package com.weil.thread;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @Name: TicketRun
 * @Description: 卖票（使用锁）
 * @Author: weil
 * @Date: 2026-12-21 09:34
 * @Version: 1.0
 */
public class TicketRun2 implements Runnable {

    // 票数
    int ticketCount = 0;
    // 重入锁
    Lock lock = new ReentrantLock();

    @Override
    public void run() {
        Thread thread = Thread.currentThread();
        while (true) {
            lock.lock();
            try {// 卖一百张
                if (ticketCount < 100) {
                    thread.sleep(100);
                    ticketCount++;
                    System.out.println(thread.getName() + "---卖第" + ticketCount + "张票");
                } else {
                    break;
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }finally {
                lock.unlock();
            }
        }
    }
}
