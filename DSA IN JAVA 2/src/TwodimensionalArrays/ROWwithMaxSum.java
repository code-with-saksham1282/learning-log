package TwodimensionalArrays;

import java.util.Scanner;

public class ROWwithMaxSum {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter no. of columns: ");
        int c = sc.nextInt();
        int arr [][] = new int[r][c];
        for (int i = 0; i <r ; i++) {
            for (int j = 0; j < c; j++){
                arr[i][j] = sc.nextInt();
                System.out.print(arr[i][j]+" ");
        }
            System.out.println();
    }
        int maxsum = Integer.MIN_VALUE;
        int rowIndex = 0;
        for (int i = 0; i <r ; i++) {
            int rowsum = 0;
            for (int j = 0; j <c ; j++) {
                rowsum+=arr[i][j];
            }
            if(rowsum>maxsum) {
                maxsum = rowsum;
                rowIndex = i;
            }
        }
        System.out.println("ROW with max sum is: "+rowIndex);
        System.out.println("And MAX sum is: "+maxsum);
    }
}
