-> OOP's Principles are of 4 types Inheritance, Polymorphism, Encapsulation, Abastraction.

=> Inheritance : Child class inherits the properties from the Base class (parent class). with help of the keyword extends we can extract the properties from the parent class to child class.
Example: class Child extends Parent { }

-> private keyword : child class will not be able to access the members in the parent class, parent members can only be accessed within that class. Example : private double salary;

-> super keyword : To call the parent class constructor, and used to initialise values present in the parent class. And If you have to explicitly access a property from the parent class we can use super keyword. 
Example : super(property1, property2, property3);

Types of Inheritance : 
-> Single Inheritance : One class extends another class.

-> Multilevel Inheritance : Here the child class becomes parent class to another child class.

-> Multiple Inheritance : One class is extending more than one class. i.e.. Two or more parent classes extending the same child class, because they may have the same parameters.
So multiple inheritance is not possible. Because this results in the confusion for the child class to extend the properties parent classes if they have same properties.

-> Hierarchical Inheritance : One parent class will be extended by many child classes.

-> Hybrid Inheritance : Combination of Simple and Multiple Inheritance.
Java doesn't support this hybrid inheritance, we can achieve this sort of functionality using interfaces.
