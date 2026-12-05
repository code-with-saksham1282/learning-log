package IF_ELSE;

import java.util.Scanner;

public class PROFITorLoss {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price: ");
        int cp = sc.nextInt();
        System.out.print("Enter Selling Price: ");
        int sp = sc.nextInt();

//        if(sp > cp){
//            System.out.println("Profit: ");
//            System.out.println(sp-cp);
//        }
//        if(cp > sp)
//            System.out.println("Loss: "+(cp-sp));
//        if(sp == cp) System.out.println("No Profit No Loss");

//        if(sp > cp){
//            System.out.println("Profit: ");
//            System.out.println(sp-cp);
//        }
//        else if(cp > sp)
//            System.out.println("Loss: "+(cp-sp));
//        else System.out.println("No Profit No Loss");
        if(sp >= cp){
            if(sp > cp){
                System.out.println("Profit: " + (sp-cp));
            }
            else{
                System.out.println("No Profit No Loss");
            }
        }
        else{
            System.out.println("Loss: " + (cp-sp));
        }
    }
}
