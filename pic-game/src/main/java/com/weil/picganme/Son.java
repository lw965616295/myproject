package com.weil.picganme;

/**
 * @Name: Son
 * @Description:
 * @Author: weil
 * @Date: 2026-08-26 15:32
 * @Version: 1.0
 */
public class Son extends Person{

    public Son() {
        super("son", 1);
    }

    @Override
    void work() {
        System.out.println("xuexi");
    }

    @Override
    public String toString() {
        return getName() + " " + getAge();
    }

}
