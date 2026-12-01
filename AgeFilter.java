
import java.util.Arrays;
import java.util.List;
public class AgeFilter {
    public static void main(String[] args) {
        //Exercise: Employee Age Filter
        //You are given a list of employee ages:45, 22, 31, 18, 52, 27, 19, 40, 24
        //Using Java Streams:
        //Filter out employees younger than 25.
        //Sort the remaining ages in ascending order.
        //Print the result.

        List<Integer> ages = Arrays.asList(45, 22, 31, 18, 52, 27, 19, 40, 24);
        ages.stream().filter(age-> age>=25).sorted().forEach(System.out::println);
    }

    
}
