package com.itproger;

import javax.swing.plaf.metal.MetalTheme;

public class Fibonacci {
    private int index;
    private long value;

    public Fibonacci(int index, long value){
        this.index = index;
        this.value = value;
    }

    public boolean isCube(){
        if (this.value < 0) {
            return false;
        }
        long num = Math.round(Math.cbrt(this.value));
        return num*num*num == this.value;
    }

    public long getValue() {
        return value;
    }

    public String toString() {
        return "Число #" + (index + 1) + " = " + value;
    }
}
