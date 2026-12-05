package ONEDIMENSIONALarray;

import java.util.Scanner;

public class MinINarray {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        int[] arr = new int[n]; // n size ka array ban gaya
        System.out.print("Enter Array Elements: ");
        // input
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <arr.length ; i++) {
            if(min>arr[i]) min = arr[i];
        }
        System.out.println(min);
    }
}
