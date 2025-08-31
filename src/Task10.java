import java.util.List;
import java.util.OptionalDouble;

public class Task10 {
    public static void main(String[] args) {

        List<Person> people = List.of(
                new Person("Roman", 25),
                new Person("Oleg", 17),
                new Person("Alena", 20),
                new Person("Stas", 17),
                new Person("Nikita", 15)
        );

        OptionalDouble averageAge = people.stream().mapToDouble(Person::getAge).average();
            if (averageAge.isPresent()){
             System.out.println(averageAge.getAsDouble());
        }
    }
}
