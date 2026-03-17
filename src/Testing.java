import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class Testing {
    public static void main(String[] args) {

        calculator(Integer::sum, 4, 5);

        calculator((a,b) -> a + b, "Hello ","World");

        //BIG QUESTION ABOUT THIS FUNCTIONAL INTERFACES FROM BELOW...
        //WHAT MAKES THEM VALUABLE?
        //I MEAN... WHERE CAN I USE THEM SO I CAN MAKE A GOOD USE OF THEM IN ANY PROBLEM SOLUTION OR WHATEVER.
        BinaryOperator<String> b1 = String::concat;
//        BinaryOperator<String> b1 = String::concat;
        System.out.println(b1.apply("Hello", " Girl"));

        BiFunction<String, String, String> b2 = String::concat;
        System.out.println(b2.apply("Hello", " Again"));

        BiPredicate<String, String> b3 = String::equalsIgnoreCase;
        System.out.println(b3.test("Hello", "Hello"));
        if (b3.test("Hello", "Hello")) {
            System.out.println(b3.test("Hello", "Hello"));
            System.out.println("It is true");
        }else {
            System.out.println(b3.test("Hello", "Hello"));
            System.out.println("Actually... false");
        }

        System.out.println("-".repeat(60));

        UnaryOperator<Integer> u1 = Integer::intValue;
        System.out.println(u1.apply(3));
    }


    private static <T> void calculator(BinaryOperator<T> function, T value1, T value2) {
        T result = function.apply(value1, value2);
        System.out.println("Result of operation: " + result);
    }
}
