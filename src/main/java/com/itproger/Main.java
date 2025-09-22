package com.itproger;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int N;
        System.out.println("Введіть число:");
        Scanner scan = new Scanner(System.in);
        N = scan.nextInt();

        long[] numbers = new  long[N];

        long a = 1, b = 1;
        for(int i=0; i<N; i++){
            long value;
            if(i == 0 || i == 1){
                value = 1;
            }else{
                value = a+b;
                a = b;
                b = value;
            }
            numbers[i] = value;
        }

        System.out.println("Перші "+N+" чисел Фібоначчі:");
        for(long num: numbers){
            System.out.print(num);
            if(Fibonacci.isCube(num)){
                System.out.print(" Це чило кубічне!");
            }
            System.out.println();
        }

    }
}