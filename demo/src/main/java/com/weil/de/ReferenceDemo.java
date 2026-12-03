package com.weil.de;

import sun.misc.VM;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * @Name: ReferenceDemo
 * @Description:
 * @Author: weil
 * @Date: 2026-01-09 10:52
 * @Version: 1.0
 */
public class ReferenceDemo {
    public static void main(String[] args) {
        Zi zi = new Zi();
        System.out.println("11");

    }

}
class Fu {
    private int a = 1;

    public Fu() {
        System.out.println("Fu初始化... " + a);
    }
    public int getA() {
        return a;
    }
}
class Zi extends Fu {
    int a = 2;

    public Zi() {
        System.out.println("Zi初始化... " + a+","+super.getA());
    }
}
