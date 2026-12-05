package ONEDIMENSIONALarray;

public class For_Each_LOOP {
    static void main() {
        int [] arr = {12,3,2,4,17,18};
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        int[] arr1 = {4,1,6,78,31,13};
        int x = arr1[0];
        x *= 2;
        System.out.println(x);
//        for(int ele : arr1){
//            ele *= 2;
//        }
//        for(int ele : arr1){
//            System.out.print(ele+" ");
//        }
    }
}
