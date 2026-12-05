package BASICS;

public class PrevsPostOperator {
    static void main() {
        int x = 5;
        System.out.println(x++);
        System.out.println(x);

        int z = 5;
        System.out.println(++z);
        System.out.println(z);

        int y = 5;
        int a = z++;
        System.out.println(a+" "+ y);
    }
}
