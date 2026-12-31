package learning.session.java8andrestapp.java8.stream;

import java.util.List;
import java.util.stream.Stream;

public class StreamMain
{
    static void main(String[] args) {
        /*
        Stream interface is used to process collections of objects
        */
        Stream<Integer> stream = Stream.of(1,2,3,4,5);
        System.out.println("The result of stream="+stream.count());

        /*
           We can use collections to create streams and process them
         */

        Stream<Integer> listStream = List.of(8,6,1,5,7).stream();
        List<Integer> sorted=listStream.sorted()
                .toList();

        System.out.println("The sorted list="+sorted);


        /*
          Lets filter all unwanted records and get the summation of resulting records
         */

        List<Integer> bigList = List.of(74, 98, 93, 43, 48, 8, 75, 72, 23, 24, 67, 42, 6,
                7, 56, 100, 65, 32, 85, 34, 29, 59, 69, 90, 47, 92, 79, 18, 64, 95, 9,
                38, 71, 16, 70, 53, 97, 41, 83, 1, 77, 50, 26, 21, 76, 36, 12, 46, 45, 49);

        int sum = bigList.stream()
                .filter(i -> i > 50)
                .reduce(0,Integer::sum);

        System.out.println("Sum of numbers > 50"+sum);

        /*
           Concat the streams
         */

        Stream<Integer> evenNumbers = Stream.of(2,4,6,8,10, 12, 18, 22, 54);
        Stream<Integer> oddNumbers = Stream.of(3,5,7,9,11, 17, 55);

        int K = Stream.concat(evenNumbers, oddNumbers)
                .reduce(0,Integer::sum);

        System.out.println("Sum of all numbers = "+ K);




    }
}
