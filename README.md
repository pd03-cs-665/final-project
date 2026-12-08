
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Laya Dang                  |
| Date         | 12/08/2026                 |
| Course       | Fall 2026                  |
| Assignment # | Final Project              |

# Assignment Overview

The goal of this project is to represent MBTA train car data (specifically Green Line cars) as Java objects, using best practice design principles. Specifically, this project implements the **State design pattern (B)**, the **Flyweight design pattern (S)**, and the **Dependency Injection pattern (S)**.

The rolling fleet stock is massive, with lots of different models working together on the same track and ongoing car replacement programs. It is not only important to keep track of what cars exist in the system, but having this data available could allow us to simulate impact on reliability and performance if more or less cars were added.

[View Presentation Slides](https://docs.google.com/presentation/d/1etFFOftkjLICen6DKorVcrq1H48WtiUEq8xo2V0qY2Q/edit?usp=sharing)

## Prerequisites

This project requires:

- Java 25 JDK
- Apache Maven 3.9 or newer

# GitHub Repository Link

https://github.com/pd03-cs-665/final-project

# Implementation Description 

> Explain the level of flexibility in your implementation, including how new object types can be easily added or removed in the future.

Because we are using the Flyweight and Dependency Injection structural design pattern, this implementation has a high level of flexibility. In the unit tests and concrete configuration example, the Green Line train fleet is used as an example, but this can easily be extended to support other models, and importantly, will not affect existing implementation when doing so.

The `TrainConfiguration` interface can be implemented to accommodate a new fleet of trains, i.e. `RedLineTrainConfiguration` which defines the intrinsic (shared) data that all red line cars should have. The `TrainConfigurationFactory` is then responsible for creating the different types of `RedLineTrainConfiguration` we wish to have.

The `Train` object itself does not create its own configuration, but instead that dependency is injected into its constructor as a `TrainConfiguration config` object. This dependency injection means it can already be created with the new `RedLineTrainConfiguration` object without any code changes necessary. From the client's perspective, creating and interacting with a `Train` object remains the same.

> Discuss the simplicity and understandability of your implementation, ensuring that it is easy for others to read and maintain.

Despite a `Train` object being relatively complex, having to store data like ID, model, current station, status, etc., the combination of the state and flyweight pattern breaks these components down and separates responsibilities.

It's configuration data, like the line it serves and its model name, is created and managed in the `trainconfiguration` package. This keeps shared configuration information (inrinsic data) separate from the individual operational details (intrinsic data) of each train.

 More complex behavioral logic, like its different statuses and location, are managed using the state design pattern. The states (moving, stopped, or in repair) are delegated to those `TrainState` object themselves instead of bloating the `Train` logic. Because both these approaches follow its standard design patterns, it is easy for other developers to immediately recognize.

> Describe how you have avoided duplicated code and why it is important.

The main advantages of the Flyweight design pattern is to save on RAM usage and avoid repeated information in different objects. The side-effect of that is we immediately avoid duplicate code by declaring those shared values once. In this case, we have one shared source of truth in `TrainConfigurationFactory` that defines the configuration for a Type 7, Type 8, or a Type 9 train, avoiding any confusion if this had to be duplicated for every `Train` object.

> If applicable, mention any design patterns you have used and explain why they were chosen.

The design patterns I chose for this assignment are:

1. **State design pattern (B)**

This pattern is the obvious choice for simulating a train in the system, as it allows us to keep track of a train's internal state and transitions. These state objects could be expanded to calculate reliability metrics related to a train's lifecycle, like delay time, frequency, and time in repair.

2. **Flyweight design pattern (S)**

Because the MBTA has over a thousand in-service rolling stock, it would be memory-intensive to load every single one, when so many share similar metadata depending on its model. For simulations, we would also like to model what adding more train cars into the system would be like. To save on RAM, the flyweight design pattern is the perfect choice to declare similar configurations only once, but still have the data accessible per Train object.

3. **Dependency inject design pattern (S)**

Going hand-in-hand with the flyweight design pattern, the dependency injection pattern allows the Train object to rely on a configuration object externally created, rather than creating it itself. As a result, different train configurations can be introduced and supplied to existing Train objects without modifying their underlying implementation. This improves flexibility, simplifies testing through dependency substitution, and makes the system easier to extend in the future.

# UML Diagram

![uml](uml/uml.svg)

# Maven Commands

We'll use Apache Maven to compile and run this project.

## Compile

```bash
mvn clean compile
```

## JUnit Tests

```bash
mvn clean test
```

## Spotbugs 

```bash
mvn spotbugs:gui
```

## Checkstyle 

```bash
mvn checkstyle:checkstyle
```
