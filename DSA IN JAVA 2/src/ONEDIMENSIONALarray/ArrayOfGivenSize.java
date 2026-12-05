package ONEDIMENSIONALarray;

import java.util.Scanner;

public class ArrayOfGivenSize {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        // I/P
        for (int i = 0; i <n ; i++) {
            arr[i] = sc.nextInt();
        }
        // O/P
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
