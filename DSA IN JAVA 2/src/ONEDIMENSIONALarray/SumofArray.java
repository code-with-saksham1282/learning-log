package ONEDIMENSIONALarray;

public class SumofArray {
    static void main() {
        int [] arr = {12,2,3,4,5,6,8};
//        int sum = 0;
//        for (int i = 0; i <arr.length ; i++) {
//            sum+= arr[i];
//        }
//        System.out.println(sum);
        // Product of Array
        int prod = 1;
        for (int i = 0; i < arr.length ; i++) {
            prod*= arr[i];
        }
        System.out.println(prod);
    }
}
