package com.weil.xx;

/**
 * @Name: Dog
 * @Description:
 * @Author: weil
 * @Date: 2026-08-26 15:08
 * @Version: 1.0
 */
public abstract class Dog {
    private int age;

    public abstract void eat();
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
