package ONEDIMENSIONALarray;

public class Merge2SortedArray {
    static void main(String[] args) {
        int [] a = {12,13,14,15,19,22};
        int b [] = {23,45,67,89,90};
        int c [] = new int[a.length+b.length];
        int i = 0, j = 0, k = 0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]) c[k++] = a[i++];
             else c[k++] = b[j++];

            }
        while(i<a.length){
            c[k++] = a[i++];
        }
        while(j<b.length){
            c[k++] = b[j++];
        }
//        for (int l = 0; l <c.length ; l++) {
//            System.out.print(c[l]+" ");
//        }
        for(int ele: c){
            System.out.print(ele+" ");
        }
        }
    }

