package ONEDIMENSIONALarray;

import java.util.Arrays;

public class ShallowCopyofArray {
    static void main() {
        int x = 10;
        int y =x; // x and y do alag alag variables hai
        int [] a = {5,2,7,8,3};
        int [] b = a; // b and a represent the same array
        b[3] = 12;
        System.out.println(a[3]);
        int[] c = Arrays.copyOf(a,a.length); // c is an entirely new array
        c[1] = 20;
        System.out.println(a[1]);
        int[] d = new int[a.length]; // d is an entirely new array
        for(int i=0;i<a.length;i++){
            d[i] = a[i];
        }
        d[2] = 70;
        System.out.println(a[2]);


    }
}
