package com.sidhika.CW;

import java.util.Arrays;

public class ques {
    public static void main(String[] args) {
        int k = 3;
        int items[] = {5,10,40,30,15};

        int s = Arrays.stream(items).max().getAsInt();
        int e = Arrays.stream(items).sum();
        int ans = e;
        while (s <= e) {
            int mid = s + (e - s) /2;
            int boxes = RequiredBoxes(items, mid);

            if (boxes <= k) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        System.out.println(ans);
    }

    public static int RequiredBoxes(int[] items, int capacityLimit) {
        int boxes = 1;
        int capacity = 0;

        for (int i = 0; i < items.length; i++) {
            if (capacity + items[i] <= capacityLimit) {
                capacity += items[i];
            } else {
                boxes++;
                capacity = items[i];
            }
        }

        return boxes;
    }
}
