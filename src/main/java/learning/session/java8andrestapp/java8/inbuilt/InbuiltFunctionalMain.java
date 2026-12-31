package learning.session.java8andrestapp.java8.inbuilt;

import java.util.Random;
import java.util.function.*;

public class InbuiltFunctionalMain {

    static void main(String[] args) {

        /*
           Function interface accepts a single argument and returns a single value
         */
        Function<Integer, Integer> function = x -> x * 10;

        System.out.println("The result of function="+function.apply(10));

        /*
          BiFunction interface accepts two arguments and returns a single value
         */

        BiFunction<Double, Double, Double> biFunction = (x, y) -> Math.sqrt(x * y);
        System.out.println("The result of biFunction="+biFunction.apply(10d, 20d));

        /*
          Consumer interface accepts a single argument and returns nothing
         */

        Consumer<Integer> consumer = x -> System.out.println("The result of consumer="+x);
        consumer.accept(10);

        /*
          Supplier interface accepts no arguments and returns a single value
         */
        Supplier<Integer> supplier = () -> {
            Random random = new Random();
            random.setSeed(System.currentTimeMillis());
            return random.nextInt(100);
        };

        System.out.println("The result of supplier="+supplier.get());

        /*
           Predicate interface accepts a single argument and returns a boolean value
         */

        Predicate<Integer> predicate = x -> x > 10;
        System.out.println("The result of predicate="+predicate.test(10));

    }
}
