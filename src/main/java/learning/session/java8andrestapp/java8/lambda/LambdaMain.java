package learning.session.java8andrestapp.java8.lambda;

public class LambdaMain {
    static void main(String[] args) {

        // implementing Adder interface using lambda expression
        Adder adder = (a, b) -> a + b;
        System.out.println("The adding result="+adder.add(10, 20));
        // implementing Adder interface using lambda expression in multilines
        Adder adder2 = (a, b) -> {
          a = a + 10;
          b = b - 10;
          return a + b;
        };
        System.out.println("The adding result multiline="+adder2.add(10, 20));

        // Passing lambda expression as parameter
        System.out.println("The adding result with lambda as parameter="+addMeFirst((a, b) -> (a* 10)  + b, 10, 20));


    }


    public static double addMeFirst(Adder adder, double a, double b)
    {
        return adder.add(a, b);
    }
}
