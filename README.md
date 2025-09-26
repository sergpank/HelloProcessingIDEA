### **Processing Development in a Professional IDE**

The Processing IDE is excellent for learning and prototyping, but its features are limited for larger-scale development. This project provides a Maven-based template to seamlessly develop Processing applications in a full-featured IDE like IntelliJ IDEA, Eclipse, or VS Code.

#### **Quick Start**

1.  **Clone or download this project.**
2.  **Open it in your preferred IDE** as a Maven project.
3.  **Run the application:**
    *   **From your IDE:** Run the `HelloProcessing.java` class.
    *   **From the command line:** Use Maven to build and run.
        ```bash
        mvn clean package
        java -jar target/HelloProcessing.jar
        ```

#### **Project Configuration Details**

Processing is, at its core, a Java library. This project configures it as a Maven dependency.

**Dependency:**
The Processing library (`processing-core`) is declared in the `pom.xml` file:
```xml
<dependency>
    <groupId>org.processing</groupId>
    <artifactId>core</artifactId>
    <version>4.4.7</version>
</dependency>
```

**Repository:**
Processing relies on JogAmp libraries for hardware-accelerated rendering, which are hosted outside of Maven Central. The required repository is also configured in `pom.xml`:
```xml
<repositories>
    <repository>
        <id>jogamp</id>
        <name>JogAmp Repository</name>
        <url>https://jogamp.org/deployment/maven</url>
    </repository>
</repositories>
```

With this setup complete, you're ready to start coding with the full power of a professional IDE and the rich ecosystem of Java and Maven.
