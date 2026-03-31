# Campus Course & Records Manager (CCRM)

## Project Overview

This project is a console-based Java application called Campus Course & Records Manager (CCRM). It is designed to help an educational institute manage students, courses, grades, and transcripts. The application also includes file utilities for importing/exporting data and backing up course data.

This is a Java SE project that is built and run locally. It is structured with clear packages and demonstrates object-oriented programming (OOP) principles such as encapsulation, inheritance, abstraction, and polymorphism. It also features robust exception handling, modern I/O with NIO.2, Streams, the Date/Time API, and includes interfaces, abstract classes, nested classes, enums, lambdas, recursion, and design patterns (Singleton & Builder).

## How to Run

To run this project, you will need to have the Java Development Kit (JDK) installed on your system.

1.  **Compile the project:**

    ```bash
    javac -d out edu/ccrm/Main.java
    ```

2.  **Run the application:**

    ```bash
    java -cp out edu.ccrm.Main
    ```

## Evolution of Java

*   **1995:** Java is first released by Sun Microsystems.
*   **1996:** JDK 1.0 is released.
*   **1998:** J2SE 1.2 is released, which includes the Swing graphical API.
*   **2004:** J2SE 5.0 is released, which includes generics, annotations, and autoboxing.
*   **2014:** Java SE 8 is released, which includes lambdas and the Stream API.
*   **2018:** Java SE 11 is released, which is a long-term support (LTS) release.
*   **2021:** Java SE 17 is released, which is the latest LTS release.

## Java ME vs. SE vs. EE

| Feature | Java ME (Micro Edition) | Java SE (Standard Edition) | Java EE (Enterprise Edition) |
| --- | --- | --- | --- |
| **Target** | Mobile and embedded devices | Desktop and server applications | Large-scale enterprise applications |
| **APIs** | Limited set of APIs | Core Java APIs | Full set of enterprise APIs |
| **Features** | Small footprint, low power | Rich set of features | Scalability, reliability, security |

## JDK/JRE/JVM Explained

*   **JVM (Java Virtual Machine):** An abstract machine that provides a runtime environment in which Java bytecode can be executed.
*   **JRE (Java Runtime Environment):** A set of software tools for the development of Java applications. It contains the JVM, class libraries, and other supporting files.
*   **JDK (Java Development Kit):** A software development environment used for developing Java applications and applets. It includes the JRE, a compiler, a debugger, and other tools.

## Windows and Eclipse Setup

### Windows

1.  Download and install the latest version of the JDK from the Oracle website.
2.  Set the `JAVA_HOME` environment variable to the path of your JDK installation.
3.  Add the `bin` directory of your JDK installation to the `PATH` environment variable.

### Eclipse

1.  Download and install the latest version of Eclipse for Java Developers from the Eclipse website.
2.  Create a new Java project in Eclipse.
3.  Copy the `edu` folder into the `src` folder of your project.
4.  Run the `Main.java` file.

## Syllabus Mapping

| Syllabus Topic | File/Class/Method |
| --- | --- |
| **OOP** | `edu.ccrm.domain.Person`, `edu.ccrm.domain.Student`, `edu.ccrm.domain.Instructor` |
| **Exception Handling** | `edu.ccrm.exception.CcrnException`, `edu.ccrm.exception.DuplicateEnrollmentException`, `edu.ccrm.exception.MaxCreditLimitExceededException` |
| **I/O** | `edu.ccrm.io.FileService` |
| **Streams** | `edu.ccrm.service.ReportService` |
| **Date/Time API** | `edu.ccrm.domain.Student` |
| **Interfaces** | `edu.ccrm.service.DataStore` |
| **Abstract Classes** | `edu.ccrm.domain.Person` |
| **Nested Classes** | `edu.ccrm.domain.Course.Builder` |
| **Enums** | `edu.ccrm.domain.Semester`, `edu.ccrm.domain.Grade` |
| **Lambdas** | `edu.ccrm.service.ReportService` |
| **Recursion** | `edu.ccrm.io.FileService` |
| **Design Patterns** | `edu.ccrm.config.AppConfig` (Singleton), `edu.ccrm.domain.Course.Builder` (Builder) |

## Enabling Assertions

To enable assertions, you need to use the `-ea` flag when running the application:

```bash
java -ea -cp out edu.ccrm.Main
```

## Usage

The application is a menu-driven console application. When you run the application, you will be presented with a menu of options. You can then choose an option to perform a specific task.

# Project BY:\
Abhishek Bochare
24BHI10006