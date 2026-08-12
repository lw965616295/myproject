package com.weil;

import java.util.ArrayList;
import java.util.List;
/**
 * VM arguments添加：
 * -verbose:gc -Xmn10M -Xms20M -Xmx20M -XX:+PrintGC
 *
 * gc以后old区加字节数组为10M，加起来大于了old generation的空间，所以抛出了异常
 * 如果调整-Xms21M,-Xmx21M,那么就不会触发gc操作也不会出现异常了。
 */
public class Oom {
    public static void main(String[] args) {
        List<byte[]> buffer = new ArrayList<byte[]>();
        buffer.add(new byte[10*1024*1024]);
    }
}