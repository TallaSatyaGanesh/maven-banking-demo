# maven-banking-demo

A Java Maven project implementing a `BankAccount` domain model with JUnit 5 unit testing, Maven Surefire HTML reporting, build lifecycle automation, and dependency/POM inspection.

## Features & Test Coverage
- **`BankAccount.java`:** Supports account creation, deposits, withdrawals, balance tracking, and input/state validation (`IllegalArgumentException`, `IllegalStateException`).
- **`BankAccountTest.java`:** 5 JUnit 5 unit tests covering initial state, deposits, withdrawals, insufficient funds handling, and negative deposit validation.

## Tech Stack
- **Java:** 17 (compiled on JDK 21)
- **Build Tool:** Apache Maven 3.10.2
- **Testing Framework:** JUnit Jupiter 5.11.0
- **Plugins:** `maven-compiler-plugin`, `maven-surefire-plugin`, `maven-surefire-report-plugin`, `maven-jar-plugin`, `maven-install-plugin`, `maven-clean-plugin`, `maven-dependency-plugin`, `maven-help-plugin`

## Project Structure
```text
maven-banking-demo/
ÃÄÄ pom.xml
ÃÄÄ README.md
ÃÄÄ .gitignore
ÀÄÄ src/
    ÃÄÄ main/java/com/ganesh/app/
    ³   ÃÄÄ App.java
    ³   ÀÄÄ BankAccount.java
    ÀÄÄ test/java/com/ganesh/app/
        ÀÄÄ BankAccountTest.java
```

## Maven Commands Demonstrated

### 1. Standard Build Lifecycle
```bash
mvn validate       # Validates pom.xml and project structure
mvn compile        # Compiles main Java sources into target/classes
mvn test           # Compiles tests and executes 5 JUnit 5 tests via Surefire
mvn package        # Bundles compiled classes into target/maven-banking-demo-1.0-SNAPSHOT.jar
mvn install        # Installs the built JAR and POM into local ~/.m2 repository
mvn clean install  # Wipes target/ and executes a fresh end-to-end build
```

### 2. Run Packaged JAR
```bash
java -cp target/maven-banking-demo-1.0-SNAPSHOT.jar com.ganesh.app.App
```

### 3. Surefire Plugin & HTML Test Report
```bash
mvn surefire:test          # Executes unit tests directly via maven-surefire-plugin
mvn surefire-report:report # Generates visual HTML test report at target/reports/surefire.html
```

### 4. Dependency & POM Inspection
```bash
mvn dependency:tree        # Displays direct and transitive dependency hierarchy
mvn help:effective-pom     # Outputs the merged POM with inherited Super POM defaults
```
