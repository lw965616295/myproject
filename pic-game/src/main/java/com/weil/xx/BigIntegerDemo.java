package com.weil.xx;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Random;

/**
 * @Name: BigIntegerDemo
 * @Description:
 * @Author: weil
 * @Date: 2026-08-24 16:42
 * @Version: 1.0
 */
public class BigIntegerDemo {
    public static void main(String[] args) {
        BigDecimal d1 = BigDecimal.valueOf(100000);
        BigDecimal d2 = BigDecimal.valueOf(2.226);
        BigDecimal d3 = BigDecimal.valueOf(-1.5);
        String reg = "[\\\\][s]";
        System.out.println("\\s".matches(reg));

    }
}
