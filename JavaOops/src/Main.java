import inheritanceExample.*;
import polymorphismExample.*;
import polymorphismExample.MethodOverLoading;

public class Main {
    public static void main(String[] args) {

//class: class is a blue print of an object.
//object :it is an instance of a class
//new key word is used for creation of objects.

//Major parts in oops: Encapsulation,Inheritance,polymorphism

//Encapsulation:It means bundling variables and methods inside single class,and controlling the access to those


//constructers:
        //they helps to assign variable values.they can be with parameters and without parameter and multiple parameters.
        //every class will have its default constructer.
//We can Assign Values to variables using constructer or getter setter it will provide more control over the data.

//Example Using Default Constructer:
Encapsulation ex1=new Encapsulation();

ex1.getName();
ex1.getAge();

//parameterised constriucter
Encapsulation ex2=new Encapsulation("Virat","28");
ex2.getName();
ex2.getAge();

//getters and setters Methods using to set a value or get a value of an object attributes.
Encapsulation ex3=new Encapsulation();
ex3.setDefaultNameAge();
ex3.getName();
ex3.getAge();

//this keyword :it refers the current class.

//2.Inheritance:
        //it referes that chid will inherits the attributes and behaviour of parents.
        //Externds Keyword is used to mention the parent class.

        ElectricCar E1=new ElectricCar();
        E1.engineType();

        //java only supports single/multilevel inheritance it does not support Multiple inheriance. reason.

        //Reason: Each time Subclass compilation it runs default constructor of super class first.in multiple inheritance it does not know the which Super class should be selected.

//polymorphism:
//plymorphism means many behaviours:
//same methods will have diffrent beahviours method overloading/overriding
//overloading also called  compile time polymorphism,overriding is called runtime polymorphism
//Example:
        //1.method overloading is same method with diffrent parameter.
        MethodOverLoading m1=new MethodOverLoading();
        m1.showName();
        m1.showName("Sugumar");

        //2.same method with same parameters but have diffrent behaviours
        MethodOverRiding m2=new MethodOverRiding();
        m2.showName();
        m2.showName("bala");
    }
}
