package com.weil;

/**
 * 栈溢出抛出StackOverflowError错误，出现此种情况是因为方法运行的时候栈的深度超过了虚拟机容许的最大深度所致
 * 一般情况下是程序错误所致的，比如写了一个死递归;也可能是-Xss太小了
 */
public class StackOverflowError {
    private static int stackDepth = 1;
    public static void stackOverflow() {
        stackDepth++;
        System.out.println(stackDepth);
        stackOverflow();
    }
    public static void main(String[] args) {
        stackOverflow();
    }

}
