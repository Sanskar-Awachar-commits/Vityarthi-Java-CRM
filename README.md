Campus Course & Records Manager (CCRM)
Project Overview
The Campus Course & Records Manager (CCRM) is a console-based Java application designed to manage student and course records for an educational institution. It is built as a Java SE project and demonstrates a wide range of core Java concepts and advanced features, including Object-Oriented Programming (OOP), modern I/O with NIO.2, the Streams API, and design patterns.

How to Run
This project requires Java Development Kit (JDK) 11 or higher.

Clone the repository:

git clone [your_repo_link]
cd CCRM_Project

Compile the code:

javac src/edu/ccrm/cli/Main.java

Run the application from the src directory:

java edu.ccrm.cli.Main

The application will launch a menu-driven command-line interface.

Java Platform & Architecture
Evolution of Java (Timeline)

1995: Java 1.0 is released, known for "Write Once, Run Anywhere."

1998: Java 2 (J2SE, J2EE, J2ME) rebrands the platform into distinct editions.

2004: Java 5 (J2SE 5.0) introduces major features like generics, enums, autoboxing, and annotations.

2014: Java 8 introduces a paradigm shift with functional programming via Lambda expressions and the Stream API.

2017: Java 9 introduces the Java Platform Module System (JPMS).

2018-Present: Oracle moves to a 6-month release cycle, with LTS (Long-Term Support) versions like Java 11 and Java 17.

Java ME vs. Java SE vs. Java EE
| Platform | Description | Use Case |
|---|---|---|
| Java SE (Standard Edition) | Core Java platform with all fundamental APIs. | Desktop applications, console applications, and foundational development. CCRM is a Java SE project. |
| Java EE (Enterprise Edition) | Set of specifications for enterprise-level applications, including web services and large-scale server-side components. | Server-side web applications, APIs, and business applications. |
| Java ME (Micro Edition) | Subset of Java SE for resource-constrained devices. | Embedded systems, mobile phones (older models), and IoT devices. |

JDK, JRE, and JVM

JDK (Java Development Kit): The complete kit for Java development. It includes the JRE and all the development tools like the compiler (javac), debugger, and archiver. It's what you need to write and compile Java code.

JRE (Java Runtime Environment): Provides the core libraries and the JVM to run Java applications. You only need the JRE to execute a compiled .class file.

JVM (Java Virtual Machine): The heart of the Java platform. It's the interpreter that runs the bytecode (.class files). It abstracts the underlying operating system, enabling Java's cross-platform capability ("Write Once, Run Anywhere").

Windows Install & Eclipse Setup

Java Installation: See the screenshots folder for a step-by-step guide on installing the JDK on Windows and verifying the installation with java -version.

Eclipse Setup: The screenshots folder also contains a guide for creating a new Java project in Eclipse and configuring the run settings.

Technical Feature Mapping
| Syllabus Topic | File(s) / Class(es) | Method(s) / Code Snippet |
|---|---|---|
| Encapsulation | Student.java, Person.java | All private fields with public getters/setters. |
| Inheritance | Student.java, Instructor.java | public class Student extends Person |
| Abstraction | Person.java | public abstract class Person, public abstract void printProfile() |
| Polymorphism | Main.java | Looping through Person objects and calling printProfile(). |
| Singleton Pattern | AppConfig.java, StudentService.java | private static final AppConfig instance = ..., public static AppConfig getInstance() |
| Builder Pattern | Course.java | public static class Builder and its methods. |
| Enums | Semester.java, Grade.java | Enum definitions with fields and constructors. |
| Checked/Unchecked Exceptions | EnrollmentService.java, FileService.java | throws MaxCreditLimitExceededException (checked) |
| Custom Exceptions | exceptions/ package | MaxCreditLimitExceededException.java, DuplicateEnrollmentException.java |
| Arrays & Lambdas | Main.java | Arrays.sort(studentArray, Comparator.comparing(Student::getRegNo)); |
| NIO.2 | FileService.java | Files.lines(), Files.walk(), Files.copy() |
| Recursion | RecursionUtil.java | getDirectorySize() method using a Files.walk Stream. |

Assertions
Assertions in Java can be enabled at runtime for development and debugging. To run the program with assertions, use the -ea flag.

java -ea edu.ccrm.cli.Main

This will cause the program to crash if an assertion fails (e.g., if a Person ID is created as null).