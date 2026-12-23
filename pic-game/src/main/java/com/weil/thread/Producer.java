package com.weil.thread;

/**
 * @Name: Producer
 * @Description: 生产者，生产面包
 * @Author: weil
 * @Date: 2026-12-21 16:25
 * @Version: 1.0
 */
public class Producer implements Runnable {

    @Override
    public void run() {
        while (true){
            synchronized (BreadManage.lock) {
                if(BreadManage.count==0){
                    break;
                }
                // 判断面包数量
                if(BreadManage.breadFlag ==0){
                    // 生产面包
                    BreadManage.breadFlag++;
                    System.out.println("生产者生产面包，唤醒消费者");
                    // 唤醒消费者
                    BreadManage.lock.notifyAll();
                }else {
                    System.out.println("生产者等待消费者消费面包");
                    // 阻塞等待，消费者消费面包
                    try {
                        BreadManage.lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}
