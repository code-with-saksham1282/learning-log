package HASHING;

import java.util.Scanner;

public class Valid_Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first String: ");
     String s = sc.nextLine();
        System.out.println("Enter second String: ");
     String t = sc.nextLine();
        System.out.println(isAnagram(s,t));
//        String s = "anagram";
//        String t = "nagaram";
//        int hash [] = new int[26];
//        if(s.length()!=t.length()) return;
//        for(int i = 0;i<s.length();i++){
//            hash[s.charAt(i)-'a']++;
//        }
//        for(int i = 0;i<t.length();i++){
//            hash[t.charAt(i)-'a']--;
//        }
//        for(int i = 0; i<hash.length;i++){
//            if(hash[i]!=0){
//                System.out.println("False");
//                return;
//            }
//        }

//        System.out.println("True");

    }
    public static boolean isAnagram(String s,String t){
        if(s.length()!=t.length()) return false;
        int[]hash  = new int[26];
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i)-'a']++;
        }
        for(int i = 0; i<t.length();i++){
            hash[t.charAt(i)-'a']--;
        }
        for(int i = 0;i<hash.length;i++){
            if(hash[i]!=0) return false;
        }
        return true;

    }
}
