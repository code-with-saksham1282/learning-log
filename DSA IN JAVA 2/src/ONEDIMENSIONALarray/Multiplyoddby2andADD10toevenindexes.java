package ONEDIMENSIONALarray;

public class Multiplyoddby2andADD10toevenindexes {
    static void main() {
        int [] arr = {1,2,3,4,5};
        for (int i = 0; i <arr.length ; i++) {
            if(i%2!=0) arr[i]*=2;
            else arr[i]+=10;
        }
        for (int i = 0; i < arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
