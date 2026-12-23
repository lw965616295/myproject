package com.weil.thread;

import java.util.concurrent.Callable;

/**
 * @Name: MyCall
 * @Description:
 * @Author: weil
 * @Date: 2026-12-20 14:53
 * @Version: 1.0
 */
public class MyCall implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        int count = 0;
        for (int i = 0; i <= 100; i++) {
            count+=i;
        }
        return count;
    }
}
