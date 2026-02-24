# Sprint 1 – Task 7 (Annotations)

## General Description

This task focuses on the use of **Java annotations** to improve code clarity,
safety, and maintainability. Through a simple class hierarchy, standard
annotations such as `@Override` and `@Deprecated` are applied in practical
scenarios involving inheritance and polymorphism.

---

# Level 1 – Basic Annotations

---

## Exercise 1 – Override

---

## Original Statement (Catalan)

Crea una jerarquia d’objectes amb tres classes: `Treballador`,
`TreballadorOnline` i `TreballadorPresencial`.

La classe `Treballador` té els atributs nom, cognom i preu/hora, i el mètode
`calcularSou()` que rep per paràmetre el nombre d’hores treballades i el
multiplica pel preu/hora. Les classes filles l’han de sobreescriure emprant
l’anotació `@Override`.

Des del `main()` de la classe principal, fes les invocacions necessàries per
demostrar el funcionament de l’anotació `@Override`.

En els treballadors presencials, al càlcul del sou s’hi suma un atribut `static`
anomenat benzina.

En els treballadors online, al càlcul del sou s’hi suma una tarifa plana
d’Internet, que serà una constant de la classe.

---

## Description

This exercise demonstrates the practical use of the `@Override` annotation
within a class hierarchy.

A base class `Worker` defines common attributes and a method
`calculateSalary(int hours)`. Two subclasses, `OnlineWorker` and `OnsiteWorker`,
override this method to provide specialized salary calculations.

The `main` method creates instances of the subclasses using the base class
reference type, demonstrating **polymorphism** and confirming that the correct
overridden method is executed at runtime.

---

## Class Structure

- `Worker`
    - Base class with common attributes
    - Defines `calculateSalary(int hours)`

- `OnlineWorker`
    - Extends `Worker`
    - Overrides `calculateSalary`
    - Adds a fixed Internet plan cost using a `static final` constant

- `OnsiteWorker`
    - Extends `Worker`
    - Overrides `calculateSalary`
    - Adds a fixed fuel allowance using a `static` attribute

- `Main`
    - Entry point of the application
    - Demonstrates polymorphism and method overriding

---

## Technologies Used

- Java
- IntelliJ IDEA

---

## Features

- Inheritance and polymorphism
- Correct use of the `@Override` annotation
- Separation of shared and specialized behavior
- Use of `static` and `static final` attributes
- Clean salary calculation logic
- Console output demonstrating runtime method dispatch

---

## Expected Output

Example console output: