import java.util.List;
import java.util.stream.Stream;

public class Task15 {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Roman", 25),
                new Person("Oleg", 17),
                new Person("Alena", 20),
                new Person("Stas", 17),
                new Person("Alex", 15)
        );
        List<Person> personList = people.stream()
                .filter(person -> person.getName().startsWith("A"))
                .filter(person -> person.getAge() > 16).toList();
        System.out.println(personList);
    }
}
