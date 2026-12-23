package com.weil.thread;

/**
 * @Name: BreadManage
 * @Description: 面包管理
 * @Author: weil
 * @Date: 2026-12-21 16:29
 * @Version: 1.0
 */
public class BreadManage {
    // 面包数，一次生产一个
    public static Integer breadFlag = 0;
    // 锁
    public static Object lock = new Object();
    // 轮次
    public static Integer count = 10;
}
