package polymorphism;

//Parent class
class Animal {
 void sound() {
     System.out.println("Animal makes a sound");
 }
}

//Child class Dog
class Dog extends Animal {
 @Override
 void sound() {
     System.out.println("Dog barks");
 }
}

//Child class Cat
class Cat extends Animal {
 @Override
 void sound() {
     System.out.println("Cat has small tail");
 }
}

//Main class
public class TestPolymorphism {
 public static void main(String[] args) {
     Dog a;  // Reference of parent class
     Cat b;
     a = new Dog();
     a.sound();    // Output: Dog barks

     b = new Cat();
     b.sound();    // Output: Cat meows
 }
}