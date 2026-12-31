package learning.session.java8andrestapp.java8.finterface;

public class FinterfaceMain
{
    static void main(String[] args) {
        Calculator calculator = new CalculatorImpl();
        int result = calculator.add(5, 3);
        System.out.println("Result: " + result);

       // double sqrtresult = calculator.sqrt(9);
       // System.out.println("Sqrt Result: " + sqrtresult);


        // +++++++++++++++++++++++++++++

        Calculator inlineCalculator = new Calculator() {
            @Override
            public int add(int a, int b) {
                return a+b;
            }

            @Override
            public int subtract(int a, int b) {
                return a-b;
            }
        };

        int inlineResult = inlineCalculator.add(5, 3);
        System.out.println("Inline Result: " + inlineResult);
    }
}
