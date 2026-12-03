package com.weil.picganme;

/**
 * @Name: Person
 * @Description:
 * @Author: weil
 * @Date: 2026-08-26 15:30
 * @Version: 1.0
 */
public abstract class Person {
    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    abstract void work();
}
