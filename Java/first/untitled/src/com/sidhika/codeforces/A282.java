package com.sidhika.codeforces;

import java.util.Scanner;

public class A282 {
    public static void main(String[] args) {

    Scanner in = new Scanner(System.in);
        int X = 0;
        //System.out.println(" enter no of operation" );
        int no = in.nextInt();
        //System.out.println("Enter Operations");

        for ( int i = 0; i < no; i++){
            String opr = in.next();
            if ( opr.contains("++")) {
                X++;
            } else {
                X--;
            }
            System.out.println(X);
        }
        System.out.println(X);


    }
}
