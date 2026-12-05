package IF_ELSE;

import java.util.Scanner;

public class AbsoluteValue {
    static void main() {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter value: ");
       int x = sc.nextInt();
       if(x<0) x= -x;
        System.out.println(x);
//       if(x>=0){
//           System.out.println(x);
//       }
//       else{
//           System.out.println(-x);
//       }
    }
}
