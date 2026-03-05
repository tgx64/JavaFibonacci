import java.util.LinkedList;

public class Main {
    //Fibonacci to 10 places:
    //0, 1, 1, 2, 3, 5, 8, 13, 21, 34,
    //10 places according to Kevin:
    //1, 1, 2, 3, 5, 8, 13, 21, 34, 55

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("wrong number of args, exiting");
            return;
        }
        int input = Integer.parseInt(args[0]);

        fibForLoop(input);
        fibForLoopKevin(input);

        LinkedList<Integer> recursiveOutput = new LinkedList<>();
        fibRecursion(recursiveOutput, input, 0, 1);
        System.out.println("Fibonacci recursion output: " + recursiveOutput);

        System.out.println("factorial output: " + factorial(input) );
    }

    public static void fibForLoop(int count){
        LinkedList<Integer> output = new LinkedList<>();
        int a = 0;
        int b = 1;
        int temp;

        for (int i = 1; i <= count; i++) {
            output.add(a);
            temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println("Fibonacci 'For Loop' output: " + output);
    }

    public static void fibForLoopKevin(int count){
        LinkedList<Integer> output = new LinkedList<>();
        int a = 1; //difference for starting at 1, 1...
        int b = 1;
        int temp;

        for (int i = 1; i <= count; i++) {
            output.add(a);
            temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println("Fibonacci 'For Loop' (Kevin) output: " + output);
    }

    public static void fibRecursion(LinkedList<Integer> output, int count, int a, int b){
        if (count <= 0) { //end condition
            return;
        }
        output.add(a);
        int temp = a + b;
        a = b;
        b = temp;

        fibRecursion(output, count-1, a, b);
    }

    public static int factorial(int count){
        if (count <= 1) { //end condition
            return 1;
        } else {
            return count * factorial(count - 1);
        }
    }
}