package com.weil.picganme;

import com.weil.xx.Dog;
import com.weil.xx.Student;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

/**
 * @Name: Demo2
 * @Description:
 * @Author: weil
 * @Date: 2026-09-11 11:45
 * @Version: 1.0
 */
public class Demo2 {
    public static void main(String[] args) {
//        AtomicInteger a = new AtomicInteger();
//        System.out.println(a.incrementAndGet());
//        addA(a);
//        System.out.println(a);
//        String s = "11";
//        updateStr(s);
//        System.out.println(s);
//        StringBuilder sb = new StringBuilder();
//        sb.append("12、23、");
//        System.out.println(sb.replace(sb.length()-1, sb.length(), "。"));

        StringJoiner sj = new StringJoiner(",");
        sj.add("1");
        sj.add("2");
        System.out.println(sj.toString());
        sj.setEmptyValue("");
        System.out.println(sj.toString());
        sj.add("3");
        System.out.println(sj.toString());

        List<String> list = new ArrayList<String>();
        Collections.addAll(list, "1", "2", "3");
        Stream.of(new String[]{});
        list.stream().distinct().forEach(System.out::println);
        List<String> list2 = new ArrayList<String>();
        Stream.concat(list.stream(), list2.stream()).count();
        Arrays.stream(new String[]{}).count();
    }

    private static void addA(AtomicInteger a) {
        a.incrementAndGet();
    }
    private static void updateStr(String s) {
        System.out.println(s);
        s="123";
    }

}
