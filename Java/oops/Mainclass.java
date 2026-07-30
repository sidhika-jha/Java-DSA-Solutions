package oops;

public class Mainclass {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.age = 20;
        p1.name = "Anuj";

        Person p2 = new Person();
        p2.age = 14;
        p2.name = "ashish";

        System.out.println(p1.age + " " + p1.name);
        System.out.println(p2.age + " " + p2.name);

//        p1.eat();
//        p2.walk();
        p2.walk(2);

    }
}
//properties
class Person {
        String name;
        int age;

//behaviour that is the method
    void walk(){
        System.out.println(name + " is walking");
    }
    void eat(){
        System.out.println(name + " is eating");
    }
    void walk(int steps){
        System.out.println(name + " walked " + steps );
    }
}

