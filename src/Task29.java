import java.util.List;
import java.util.stream.Collectors;

public class Task29 {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Roman", 25),
                new Person("Oleg", 17),
                new Person("Alena", 20),
                new Person("Nikita", 15)
        );
        people.stream().collect(Collectors.groupingBy(Person::isAdult));

    }
}
