import java.util.Comparator;
import java.util.List;

public class Task7 {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Roman", 25),
                new Person("Oleg", 17),
                new Person("Alena", 20),
                new Person("Nikita", 15)
        );

        List<Person> result = people.stream().sorted(Comparator.comparingInt(Person::getAge)).toList();
        System.out.println(result);
    }
}

