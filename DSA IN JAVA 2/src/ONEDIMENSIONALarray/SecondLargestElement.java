package ONEDIMENSIONALarray;

public class SecondLargestElement {
    static void main() {
    int arr [] ={12,13,114,11,211,90};
    int n = arr.length;
//    int max = Integer.MIN_VALUE;
//        for (int i = 0; i <n ; i++) {
//            if(max<arr[i]) max = arr[i];
//        }
//        System.out.println(max);
//        for (int i = 0; i <n ; i++) {
//            if(max == arr[i]) arr[i] = -1;
//        }
//        int smax = -1;
//        for (int i = 0; i <n ; i++) {
//           if(arr[i]>smax)  smax = arr[i];
//        }
//        System.out.println(smax);
        int max = -1, smax = -1;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                smax = max;
                max = arr[i];
            }
            else if(arr[i]>smax && arr[i]!=max) smax = arr[i];
        }
        System.out.println(max);
            System.out.print(smax);

    }

}
