package TwodimensionalArrays;

public class SearchinRowColumnSortedMatrix {
    static void main() {
        int arr [][] = {
                {1,2,3,4,},
                {8,9,10,11},
                {21,22,23,24}
        };
                int target = 29;

                int m = arr.length, n = arr[0].length;

                int i = 0, j = n - 1;
                boolean found = false;

                while(i < m && j >= 0){
                    if(arr[i][j] < target){
                        i++;
                    }
                    else if(arr[i][j] > target){
                        j--;
                    }
                    else{
                        System.out.println("Target Found at index: " + i + "," + j);
                        found = true;
                        break;
                    }
                }

                if(!found){
                    System.out.println("Target not found");
                }
            }
        }
//        int target = 23;
//        int m = arr.length, n = arr[0].length;
//        int i= 0, j = n-1;
//        while(i<m && j>=0){
//            if(arr[i][j]<target) i++;
//            else if (arr[i][j]>target) j--;
//            else{
//                System.out.println("Target Found");
//                break;
//            }
//        }
//       if(arr[i][j]!=target) System.out.println("Target not found");
//    }
//}
