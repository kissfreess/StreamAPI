import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task13 {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Roman", 25),
                new Person("Oleg", 17),
                new Person("Alena", 20),
                new Person("Stas", 17),
                new Person("Nikita", 15)
        );
        Map<String, Integer> map = people.stream().collect(Collectors.toMap(Person::getName, Person::getAge));
        System.out.println(map);
    }
}
