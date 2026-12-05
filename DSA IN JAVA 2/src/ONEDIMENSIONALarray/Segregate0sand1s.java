package ONEDIMENSIONALarray;

public class Segregate0sand1s {
    static void main() {
        int[] arr = {0, 1, 0, 1, 0, 0, 1, 1, 0};
//        int zeros = 0, ones = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == 0) zeros++;
//            else ones++;
//        }
//        for (int i = 0; i < zeros; i++) {
//            arr[i] = 0;
//        }
//        for (int i = zeros; i < arr.length; i++) {
//            arr[i] = 1;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
        // 1 pass solution
       /* int i = 0, j = arr.length-1;
        while(i<j){
            if(arr[i]==0) i++;
            else if(arr[j]==1) j--;
                // if(i>j) break;
            else if(arr[i]==1 && arr[j]==0){
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }*/
        int i = 0, j = arr.length - 1;
        while (i < j) {
            if (arr[i] == 0) i++;
            else if (arr[j] == 1) j--;
            else {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
               j--;
            }
        }
        for (int k = 0; k < arr.length ; k++) {
            System.out.print(arr[k]+" ");
        }
    }
}