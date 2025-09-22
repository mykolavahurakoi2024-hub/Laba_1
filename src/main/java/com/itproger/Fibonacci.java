package com.itproger;

import javax.swing.plaf.metal.MetalTheme;
//Клас фібоначі
public class Fibonacci {
    private int index;
    private long value;

    public Fibonacci(int index, long value){
        this.index = index;
        this.value = value;
    }

    public static boolean isCube(long value){
        long num = Math.round(Math.cbrt(value));
        return num*num*num == value;
    }

    public long getValue() {
        return value;
    }
}
