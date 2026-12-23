package com.weil.thread;

/**
 * @Name: TicketRun
 * @Description: 卖票
 * @Author: weil
 * @Date: 2026-12-21 09:34
 * @Version: 1.0
 */
public class TicketRun implements Runnable {

    // 票数
    int ticketCount = 0;
    @Override
    public void run() {
        Thread thread = Thread.currentThread();
        while (true){
            synchronized (this) {
                // 卖一百张
                if(ticketCount < 100){
                    try {
                        thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ticketCount++;
                    System.out.println(thread.getName()+"---卖第"+ticketCount+"张票");
                }else {
                    break;
                }
            }
        }
    }
}
