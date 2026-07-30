//package com.sidhika.codeforces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;



public class A507 {
      static class Pair {
        int days;
        int index;

        Pair(int days, int index) {
              this.days = days;
              this.index = index;
          }
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //System.out.println("Enter no of instruments");
        int n = in.nextInt();
        //System.out.println("Enter no of maxdays");
        int k = in.nextInt();

        ArrayList<Pair> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int days = in.nextInt();
            list.add(new Pair(days, i + 1));
        }
        list.sort(Comparator.comparingInt(a -> a.days));

        ArrayList<Integer> result = new ArrayList<>();

        for (Pair p : list) {
            if (p.days <= k) {
                k -= p.days;
                result.add(p.index);
            } else {
                break;
            }
        }

        System.out.println(result.size());
        for (int idx : result) {
            System.out.print(idx + " ");
        }
    }
}
