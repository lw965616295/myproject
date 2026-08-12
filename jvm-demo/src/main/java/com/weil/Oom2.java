package com.weil;

import java.util.ArrayList;
import java.util.List;

/**
 * VM arguments添加：
 * -verbose:gc -Xmx50m -Xms50m
 *
 * 当对象大于新生代剩余内存的时候，将直接放入老年代，当老年代剩余内存还是无法放下的时候，触发垃圾收集，收集后还是不能放下就会抛出内存溢出异常了
 */
public class Oom2 {
    public static void main(String[] args) {
        List<HeapOOMObject> list = new ArrayList<HeapOOMObject>();
        while (true) {
            list.add(new HeapOOMObject());
        }
    }

    private static class HeapOOMObject {
    }
}

