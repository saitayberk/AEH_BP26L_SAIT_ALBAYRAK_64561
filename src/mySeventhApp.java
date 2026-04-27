public class mySeventhApp {

    public static void main(String[] args) {

        Person person1 = new Person();

        person1.name = "John";
        person1.age = 20;
        person1.className = "BP24L";
        person1.dateOfBirth = "01-01-2005";

        person1.introduceYourself();

        person1.growOld(10);

        System.out.println("After growing older:");

        person1.introduceYourself();

        person1.beYounger();

        System.out.println("After becoming younger:");

        person1.introduceYourself();
    }
}

