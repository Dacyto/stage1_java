import java.util.List;
import java.util.ArrayList;


public final class Person {
    private final String name;
    private final int age;
    private final List<String> hobbies; //изменяемый тип


    //конструктор
    public Person(String name, int age, List<String> hobbies){
        this.name = name;
        this.age = age;

        this.hobbies = new ArrayList<>(hobbies);
    }

    //геттеры
    public String getName() {
        return  name;
    }

    public int getAge() {
        return  age;
    }

    //возвращаем копию списка
    public List<String> getHobbies() {
        return new ArrayList<>(hobbies);
    }

    @Override
    public String toString() {
        return "Person {name = " + name + ",age = " + age + ", hobbies = " + hobbies + "}";
    }
}
