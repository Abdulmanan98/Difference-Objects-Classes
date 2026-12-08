# Difference-Objects-Classes

## Discussion: Classes and Objects in Java

In Java, a **class** is a blueprint that describes what a particular type of thing should contain and what it should be able to do. A class can define fields, which store information, and methods, which describe actions. For example, a `Student` class can define information such as a student's name and major, along with a method that displays an introduction.

An **object** is an actual instance created from a class. When a program creates an object, it can give that object its own values for the fields defined by the class. In the example in this project, `student1` and `student2` are two different objects created from the same `Student` class. They share the same structure and behavior, but each object stores different student information.

The main difference is that a class defines the structure, while an object is a usable instance of that structure. I think of a class like a blueprint for building a house. The blueprint explains the design, but it is not the actual house. The completed houses are like objects: they follow the same general design but can have different colors, owners, or furnishings. In Java, the `new` keyword is used with a constructor to create an object from a class. This relationship makes it possible to organize code, reuse designs, and represent multiple individual items without writing a completely separate class for each one (Oracle, n.d.).

## Project Files

- `Student.java` defines the `Student` class, its instance fields, constructor, and method.
- `Main.java` creates two Student objects and calls their `introduce()` methods.

## How to Compile and Run

From this folder, open a terminal and run:

```bash
javac Student.java Main.java
java Main
```

Expected output:

```text
My name is Alex and my major is Computer Science.
My name is Jordan and my major is Information Technology.
```

## References

Oracle. (n.d.). *Object-oriented programming concepts: What is an object? What is a class?* The Java Tutorials. https://docs.oracle.com/javase/tutorial/java/concepts/
