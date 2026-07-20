# Part 01 — Maven Lab Practical Tasks
 
**Module:** IN2201 - Software Engineering  
**Student:** Teshan Pamodya  
**Registration Number:** 245097F  

## Project Structure

```
part01-maven-lab/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/mycompany/app/
    │   │   └── App.java
    │   └── resources/
    │       └── app.properties          ← filtered at build time
    └── test/
        └── java/com/mycompany/app/
            └── AppTest.java
```

---

## Build & Run Instructions

> Requires Java 17+ and Apache Maven 3.6+.

```bash
# 1. Remove previous build artefacts
mvn clean

# 2. Compile source code
mvn compile

# 3. Execute the test suite
mvn test

# 4. Package into a JAR
mvn package

# 5. Install artefact into the local Maven repository
mvn install

# 6. Run the executable JAR
java -jar target/hello-world-1.0-SNAPSHOT.jar
```

Expected output:
```
=== Hello World! ===
App Name   : HelloWorldApp
App Version: 1.0.0
```
