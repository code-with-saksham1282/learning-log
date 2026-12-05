package ONEDIMENSIONALarray;

public class WaveArray {
    static void main() {
      //  swapping in pairs
        int arr [] = {14,15,18,96,100};
        int i = 0, j =1;
        while (j<arr.length) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
            i += 2;
            j += 2;
        }
//            for (int i = 0; i < arr.length ; i+=2) {
//                if(i== arr.length-1) break;
//                int temp = arr[i];
//                arr[i] = arr[i+1];
//                arr[i+1] = temp;
//        }
        for (int l = 0; l <arr.length ; l++) {
            System.out.print(arr[l]+" ");
        }
    }
}
