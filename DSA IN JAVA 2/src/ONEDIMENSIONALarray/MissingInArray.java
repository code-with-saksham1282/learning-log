package ONEDIMENSIONALarray;

public class MissingInArray {
    static void main() {
        int[] arr = {1,2,3,4,6};
        int missing = missingNum(arr);
        System.out.print("Missing number is: " + missing);
    }
        static int missingNum( int[] arr){
            long n = arr.length+1;
        long sum1ton = n*(n+1)/2;
        long sum = 0;
        for(int ele: arr){
            sum+=ele;
        }
        return (int)(sum1ton-sum);
        }
    }

