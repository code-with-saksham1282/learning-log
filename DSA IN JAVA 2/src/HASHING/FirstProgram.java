package HASHING;

import java.util.Scanner;

public class FirstProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i;
        int[] arr = new int[n];
        for( i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        for ( i = 1; i < n; i++) {
           if(arr[i]>max) {
               max = arr[i];
           }
        }
        int hash [] = new int[max+1];
        for ( i = 0; i < arr.length ; i++) {
            hash[arr[i]]++;
        }
        int q = sc.nextInt();
        while(q>0){
            int num = sc.nextInt();
            if(num>max){
                System.out.println(0);
            }
            else{
                System.out.println(hash[num]);
            }
            q--;
        }
    }
}
