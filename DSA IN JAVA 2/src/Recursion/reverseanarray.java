package Recursion;

import java.util.Scanner;

public class reverseanarray {
    static  void reverse(int first, int last,int[] arr) {
        if(first>=last) return;
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
        reverse(first+1,last-1,arr);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        int i;
       for (i = 0; i <n; i++) {
           arr[i] = sc.nextInt();
       }
           reverse(0, n - 1, arr);
        System.out.println("Reversed Array");
        for (i = 0; i <n ; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
