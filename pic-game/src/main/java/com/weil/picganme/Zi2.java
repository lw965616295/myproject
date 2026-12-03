package com.weil.picganme;

import com.weil.xx.Fu;

/**
 * @Name: Zi2
 * @Description:
 * @Author: weil
 * @Date: 2026-08-24 14:23
 * @Version: 1.0
 */
public class Zi2 extends Fu implements Cloneable {
    int getAge() {
        return age;
    }

    protected void getFu3() {
        super.getFu2();
    }

    protected Object getClone() throws CloneNotSupportedException {
        return clone();
    }
}
