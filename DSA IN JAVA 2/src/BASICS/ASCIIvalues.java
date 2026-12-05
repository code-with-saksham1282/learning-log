package BASICS;

public class ASCIIvalues {
    static void main() {
        char ch = '!';
        int a = ch; // implicit typecasting
        System.out.println(a);
        char ch1 = 'a';
        System.out.println((int) ch1);
        char ch2 = '3';
        int b = (int)ch2;
        System.out.println(b);
       // System.out.println(ch2+2);
        System.out.println(2+'Z'); // char +char = int
        int x = 91000000;
        char c = (char)x;
        System.out.println(c);
        char r = ' ';
        System.out.println((int)r);
    }
}
