package TwodimensionalArrays;



public class TransposeofMatrix {
//    public static void main(String[] args ) {
//
//        int arr[][] = {
//                {4,5,6},
//                {1,2,3},
//                {7,8,9}
//        };
//        for (int i = 0; i <arr.length ; i++) {
//            for (int j = 0; j <i ; j++) {
//                int temp = arr[i][j]; // this method is for square matrix
//                arr[i][j] = arr[j][i];
//                arr[j][i] = temp;
//            }
//        }
//        for (int i = 0; i < arr.length ; i++) {
//            for (int j = 0; j <arr[0].length ; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//
//    }
        public static void main(String[] args) {

            int arr[][] = {
                    {4,5,6},
                {1,2,3},
                {7,8,9},
                    {11,23,1}
            };

            int transpose[][] = new int[arr[0].length][arr.length]; //  we know that arr.length:- no. of rows and arr[0].length:- no. of cols

            for(int i = 0; i < arr.length; i++){
                for(int j = 0; j < arr[0].length; j++){
                    transpose[j][i] = arr[i][j]; // this method is applicable for both rectangular and sq. matrices
                }
            }

            for(int i = 0; i < transpose.length; i++){
                for(int j = 0; j < transpose[0].length; j++){
                    System.out.print(transpose[i][j] + " ");
                }
                System.out.println();
            }
        }
    }



