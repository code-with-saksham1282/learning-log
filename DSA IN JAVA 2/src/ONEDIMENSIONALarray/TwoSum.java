package ONEDIMENSIONALarray;

import java.util.Scanner;

public class TwoSum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < arr.length ; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter target: ");
        int target = sc.nextInt();
        boolean flag = false;
        for (int i = 0; i <arr.length ; i++) {
            for (int j = i+1; j < arr.length ; j++) {

            if(arr[i]+arr[j]==target) {
                System.out.println("Target Found");
                flag = true;
                break;
               }
            }
        }
        if(flag == false) System.out.println("Target not found");
    }
}
