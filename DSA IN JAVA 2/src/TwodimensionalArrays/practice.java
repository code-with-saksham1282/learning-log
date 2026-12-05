package TwodimensionalArrays;
import java.util.Stack;
public class practice {
    static void main() {

                Stack<String> animals= new Stack<>();

                animals.push("Lion");
                animals.push("Dog");
                animals.push("Horse");
                animals.push("Cat");

                System.out.println("Stack: " + animals);

                System.out.println(animals.peek());

                animals.pop();

                System.out.println("Stack: " + animals);

                System.out.println(animals.peek());
            }
        }


