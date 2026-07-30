package com.sidhika;

import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
//        int count = 1;
//        while(count != 5){
//            System.out.println(count);
//            count++;

        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

//        int max = a;
//        if(b>max){
//            max =b;
//            System.out.println(max);
//
//
//        }else if(c>max){
//            max = c;
//            System.out.println(max);
        int max = Math.max(c, Math.max(a,b));
        System.out.println(max);


        }

    }

