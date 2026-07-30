package com.sidhika.methodsandfunctions;

import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
//        sum();

//        int ans = sum2();
//        System.out.println(ans);

int ans = sum3(20,30); //passing the values
        System.out.println(ans);


    }

//static void sum() {
//            Scanner in = new Scanner(System.in);
//            System.out.println("Enter No 1:");
//            int num1 = in.nextInt();
//            System.out.println("Enter no 2:");
//            int num2 = in.nextInt();
//            int sum = num1 + num2;
//            System.out.println("The sum is :" + sum);
            /* Here we dont enter any return type as we are not returning the value
            due to it  function name has void in it
             */

//static  int sum2(){
//        Scanner in = new Scanner(System.in);
//    System.out.println("Enter No 1:");
//    int num1 = in.nextInt();
//    System.out.println("Enter no 2:");
//    int num2 = in.nextInt();
//    int sum = num1 + num2;
//    return sum;
//    /*here returns = function is over khatam /*
//
//}
static int sum3 (int a , int b){
    int sum = a + b;
    return sum;

}
}
