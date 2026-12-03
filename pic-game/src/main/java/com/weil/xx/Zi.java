package com.weil.xx;

import java.util.Objects;

/**
 * @Name: Zi
 * @Description:
 * @Author: weil
 * @Date: 2026-08-21 17:16
 * @Version: 1.0
 */
public class Zi extends Fu {
    private String name;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zi zi = (Zi) o;
        return Objects.equals(name, zi.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public static void getZi() {

        System.out.println("zi");
    }
    void test(){
        int a =this.age;
    }
}
