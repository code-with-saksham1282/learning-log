package IF_ELSE;

import java.util.Scanner;

public class Integerornot {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double n = sc.nextDouble();
        int x = (int)n;
        if(n == (double)x) System.out.println("INTEGER");
        else System.out.println("Not an INTEGER");


    }

}
