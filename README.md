# maven-banking-demo

A Java Maven project implementing a `BankAccount` domain model with **dual unit testing (JUnit 5 + TestNG)**, Maven Surefire HTML reporting, build lifecycle automation, and dependency/POM inspection.

## Features & Test Coverage
- **`BankAccount.java`:** Supports account creation, deposits, withdrawals, balance tracking, and input/state validation (`IllegalArgumentException`, `IllegalStateException`).
- **`BankAccountTest.java` (JUnit 5):** 5 unit tests covering initial state, deposits, withdrawals, insufficient funds handling, and negative deposit validation.
- **`BankAccountTestNGTest.java` (TestNG):** 2 unit tests organized into `smoke` and `regression` groups verifying deposits and overdraft exceptions.

## Tech Stack
- **Java:** 17 (compiled on JDK 21)
- **Build Tool:** Apache Maven 3.10.2
- **Testing Frameworks:** JUnit Jupiter 5.11.0 & TestNG 7.10.2 (via `testng-engine` 1.0.4)
- **Plugins:** `maven-compiler-plugin`, `maven-surefire-plugin`, `maven-surefire-report-plugin`, `maven-jar-plugin`, `maven-install-plugin`, `maven-clean-plugin`, `maven-dependency-plugin`, `maven-help-plugin`

## Project Structure
```text
maven-banking-demo/
+-- pom.xml                                              # Project Object Model (dependencies, Java version, plugins)
+-- README.md                                            # Project documentation & CLI command reference
+-- .gitignore                                           # Excludes build outputs (target/, *.jar, *.class) from Git
+-- .mvn/                                                # Optional project-level JVM & Maven CLI config files
+-- src/
    +-- main/java/com/ganesh/app/                        # Production application code
    ¦   +-- BankAccount.java                             # Core banking domain logic & validation rules
    ¦   +-- App.java                                     # Main entry point demonstrating transactions
    +-- test/java/com/ganesh/app/                        # Automated unit test suites (7 total tests)
        +-- BankAccountTest.java                         # 5 JUnit 5 test cases
        +-- BankAccountTestNGTest.java                   # 2 TestNG test cases (smoke & regression)