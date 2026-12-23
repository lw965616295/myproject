package com.weil.xx;

/**
 * @Name: Student
 * @Description:
 * @Author: weil
 * @Date: 2026-11-10 16:37
 * @Version: 1.0
 */
public class Student {
   private String name;
   private Integer age;

    public Student() {
    }

    public Student(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public static String getStr(){
        return "aa";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
