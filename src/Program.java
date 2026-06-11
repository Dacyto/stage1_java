import java.util.ArrayList;
import java.util.List;

public class Program {

    public static void main(String args[]){
        List<String> personHobbies = new ArrayList<>();
        personHobbies.add("Hockey");
        personHobbies.add("Reading");

        Person person = new Person("Vladimir", 25, personHobbies);
        System.out.println("До изменений: " + person);

        //попытка добавить данные
        personHobbies.add("Volleyball");
        System.out.println("после изменения списка: " + person);

        //попытка изменить через геттер
        person.getHobbies().add("Swimming");


        System.out.println("Финальное состояние: " + person);

    }
}
