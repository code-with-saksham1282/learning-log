package TwodimensionalArrays;

import java.util.Scanner;

public class FOReachloopin2Darray {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Rows: ");
        int m = sc.nextInt();
        System.out.print("Enter Cols: ");
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        System.out.println("Enter Array Elements: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for(int row []: arr){ // saare 1 d array cover karega
            for(int ele: row){ // aur ye saare elements in all 1D array to print a 2D array
                System.out.print(ele+" ");
             }
            System.out.println();
            }
        }
    }

