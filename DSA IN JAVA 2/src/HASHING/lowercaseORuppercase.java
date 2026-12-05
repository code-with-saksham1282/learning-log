package HASHING;

import java.util.Scanner;

public class lowercaseORuppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int hash [] = new int[26];
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i)-'a']++;
        }
        int q = sc.nextInt();
        while(q>0){
            char qy = Character.toLowerCase(sc.next().charAt(0));
            if(qy>='a' && qy<='z'){
                System.out.println(hash[qy-'a']);
            }
            else{
                System.out.println(0);
            }
            q--;
        }
    }
}
