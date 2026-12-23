package com.weil.picganme;

import com.weil.xx.Student;

import java.util.ArrayList;
import java.util.List;

/**
 * @Name: Demo3
 * @Description:
 * @Author: weil
 * @Date: 2026-12-16 10:52
 * @Version: 1.0
 */
public class Demo3 {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan", 11);
        Student s2 = new Student("lisi", 9);
        Student s3 = new Student("wangwu", 15);
        Student s4 = new Student("lili", null);
        Student s5 = new Student("zz", null);
        Student s6 = new Student("kk", 16);
        List<Student> students = new ArrayList<Student>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        students.add(s6);
        // 按年龄从小到大排序，空值放最后
        students.sort((o1, o2) -> {
            if(o1.getAge() == null){
                // 新加入的年纪为空，排最后
                return 1;
            } else if(o2.getAge() == null){
                // 新的不为空，遇到旧的为空，旧的放后面
                return -1;
            } else {
                return o1.getAge() - o2.getAge();
            }
        });
        System.out.println(students);
    }
}
