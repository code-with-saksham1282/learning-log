package TwodimensionalArrays;

public class Rotateby90degreeClockwise {
    static void main() {
        int arr[][] = {
                {23,34,45,67},
                {22,10,11,15},
                {44,36,37,89},
                {24,55,54,97}
        };
        // transpose
        for (int i = 1; i <arr.length ; i++) {
            for (int j = 0; j <i ; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        // reverse horizontally each row
        for (int i = 0; i < arr.length ; i++) {
            int first = 0, last = arr.length-1;
            while(first<last){
                int temp = arr[i][first];
                arr[i][first] = arr[i][last];
                arr[i][last] = temp;
                    first++;
                    last--;
            }
        }
        for(int row []: arr){
            for(int ele: row){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
