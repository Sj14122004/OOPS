public class OOPS {
    public static void main(String args[]){
        Pen p1 = new Pen();
        Student z1 = new Student();
        Student z2 = new Student();
        Student z3 = new Student();
        z1.school = "gfh";
        p1.setColor("Green");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        Bank b1 = new Bank();
        b1.setBal(100);
        System.out.println(b1.getBal());
        Student s1 = new Student("Shivam");
        // Student s2 = new Student(21);
        int m1[] = {1,2,3};
        s1.marks = m1;
        s1.age = 31;
        // s2.name = "Shviam";
        Student s2 = new Student(s1);
        s1.age = 5000;
        System.out.println(s2.name);
        System.out.println(s2.age);
        for(int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }
        Fish starfish = new Fish();
        starfish.swim();
        starfish.breathe ();
        starfish.eat();
        Chicken c1 = new Chicken();
        c1.walk();
        c1.eat();
        Pigeon f1 = new Pigeon();
        f1.eat();
        f1.walk();
        Beer j1 = new Beer();
        j1.eat();
        System.out.println(z2.school);
        System.out.println(z3.school);
    }
}

class Pen {
    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }
    void setTip(int newTip) {
        tip = newTip;
    }
}

class Student {
    String name;
    int age;
    String grade;
    int percentage;
    int marks[];
    static String school;
    Student() {

    }
    Student(Student s1) {
        this.name = s1.name;
        this.age = s1.age;
        this.marks = s1.marks;
    }
    Student(String name) {
        this.name = name;
    }
    Student(int age) {
        this.age = age;
    }
    Student(int marks[]) {
        this.marks = marks;
    } 
    void calcPercentage(int math, int sci, int sst) {
        percentage = (math+sci+sst)/ 3;
    }
}

class Bank {
    public String name;
    private int amount;
    void setBal(int amu) {
        amount = amu;
    }
    int getBal() {
        return this.amount;
    }
}

class Animal {
    String eat;
    void eat() {
        System.out.println("eats");
    }
    void breathe() {
        System.out.println("breathe");
    }
}

class Fish extends Animal{
    void swim() {
        System.out.println("it swim");
    }
}

abstract class Bird {
    void eat() {
        System.out.println("bird easts");
    }
    abstract void walk();
}

class Pigeon extends Bird {
    void walk() {
        System.out.println("it fly");
    }
}

class Chicken extends Bird {
    void walk() {
        System.out.println("walk on two foot");
    }
}

interface Carnivore {
    void eat();
}

interface Herbivore {
    void eat();
}

class Beer implements Carnivore, Herbivore {
    public void eat () {
        System.out.println("eat meat and herb");
    }
}