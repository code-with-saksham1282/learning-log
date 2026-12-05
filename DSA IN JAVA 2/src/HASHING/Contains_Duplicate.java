package HASHING;

import java.util.HashSet;
import java.util.Scanner;

public class Contains_Duplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nums[] = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
//        int max = nums[0];
//        for (int i = 1; i < nums.length; i++) {
//            if (nums[i] > max) max = nums[i];
//        }
//        int hash[] = new int[max + 1];
//        for (int i = 0; i < nums.length; i++) {
//            hash[nums[i]]++;
//            if (hash[nums[i]] > 1) {
//                System.out.println("True");
//                return;
//            }
//            }
//        System.out.println("False");

        // By using HashSet
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if(set.contains(num)){
                System.out.println("True");
                return;
            }
            set.add(num);
//            if (!set.add(num)) {
//                System.out.println("TRUE");
//                return;
//            }
        }
        System.out.println("False");

    }
    }
