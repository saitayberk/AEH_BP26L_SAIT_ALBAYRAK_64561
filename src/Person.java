public class Person {

    String name;
    int age;
    String className;
    String dateOfBirth;

    void introduceYourself() {
        System.out.println("My name is " + name);
        System.out.println("I am " + age + " years old");
        System.out.println("Class: " + className);
        System.out.println("Date of birth: " + dateOfBirth);
    }

    void growOld(int x) {
        age += x;
    }

    void beYounger() {
        age--;
    }
}