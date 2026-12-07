import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Person{
    private String name;
    private Integer age;

    public Person(String name){
        this.name = name;
    }

    public Person(String name, Integer age){
        this.name = name;
        this.age = age;
    }

    public void printName(Person p){
        System.out.println(this.name);
    }


    public String getName() { return this.name; }
    public Integer getAge() { return this.age; }

    public void setName(String name) { this.name = name; }
    public void setAge(Integer age) { this.age = age; }

    @Override
    public String toString(){
        return "Person: {name: " + this.name + ", age: " + this.age + "}";
    }

}

public class Main {
    public static void main(String[] args) {
         Person a = new Person("name A", 38);
         Person b = new Person("name B", 28);
         Person c = new Person("name C", 48);
         Person d = new Person("name D", 58);

         List<Person> personList = Arrays.asList(a, b, c, d);
         personList.forEach(person -> System.out.println(person)); //Lambda

         System.out.println();

         personList.forEach(System.out::println); //Method References

         System.out.println();

         personList.stream().map(person -> person.getAge()).forEach(System.out::println); //Lambda

         System.out.println();

        personList.stream().map(Person::getAge).forEach(System.out::println); //Method References

        List<String> names = Arrays.asList("D", "E", "F");
        List<Person> newPerson = names.stream().map(name -> new Person(name)).collect(Collectors.toList()); //Lambda

        List<Person> newPerson2 = names.stream().map(Person::new).collect(Collectors.toList()); //Method References

        personList.forEach(a::printName);
        personList.forEach(b::printName);
        personList.forEach(c::printName);
        personList.forEach(d::printName);

    }
}