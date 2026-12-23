package com.weil.thread;

/**
 * @Name: Consumer
 * @Description: 消费者-消费面包
 * @Author: weil
 * @Date: 2026-12-21 16:28
 * @Version: 1.0
 */
public class Consumer implements Runnable {
    @Override
    public void run() {
        while (true){
            synchronized (BreadManage.lock) {
                if(BreadManage.count==0){
                    break;
                }
                // 判断面包数量
                if(BreadManage.breadFlag !=0){
                    // 消费面包
                    BreadManage.breadFlag--;
                    BreadManage.count--;
                    System.out.println("消费者消费面包，唤醒生产者，还剩"+BreadManage.count+"次");
                    // 唤醒生产者，唤醒这把锁绑定的线程
                    BreadManage.lock.notifyAll();
                }else {
                    System.out.println("消费者等待生产者生产面包");
                    // 阻塞等待，生产者生产面包
                    try {
                        // 当前线程与锁进行绑定
                        BreadManage.lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}
