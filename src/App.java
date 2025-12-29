import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        
        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Student("Yevgeniy", "Tyo", 2.5));
        people.add(new Student("Emil", "Sabirzhanov", 3.2));
        people.add(new Employee("Assan", "Dairabayev", "Dev", 50000.00));
        
        Collections.sort(people);
        
        printData(people);
    }
    
    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf("%s earns %.2f tenge%n", 
                person.toString(), person.getPaymentAmount());
        }
    }
}
