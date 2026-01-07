Markdown

# Java Selenium Facade Design Pattern

This repository demonstrates the implementation of the **Facade Design Pattern** in a Selenium Automation Framework. The primary goal of this pattern is to provide a **simplified interface** to the complex set of Selenium WebDriver actions, hiding the intricacies of waits, exception handling, and JavaScript interactions.



## 🎯 What is the Facade Pattern?

In Test Automation, "raw" Selenium calls can become verbose and repetitive. We often need to repeat logic for Explicit Waits, scrolling, or handling `StaleElementReferenceException`.

The **Facade Pattern** creates a wrapper (often called `UserActions` or `ActionEngine`) that sits between your Page Objects and the WebDriver.

### The Problem (Without Facade)
Your Page Objects are cluttered with technical WebDriver logic:
```java
// Page Object Code
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submitBtn")));
driver.findElement(By.id("submitBtn")).click();
The Solution (With Facade)
Your Page Objects focus purely on business logic, delegating the "how" to the Facade:

Java

// Page Object Code
actions.click(By.id("submitBtn")); // internal logic handles the wait & click
🚀 Key Benefits
Simplified Interface: Provides clean methods like click(), type(), select() that handle the heavy lifting internally.

Centralized Control: Logic for Explicit Waits and Exception Handling is managed in one place. If you need to change the wait strategy, you only update the Facade class.

Cleaner Code: Page Objects become smaller and easier to read.

🛠️ Tech Stack
Language: Java (JDK 8+)

Automation: Selenium WebDriver

Test Runner: TestNG

Build Tool: Maven

📂 Project Structure
Plaintext

JavaSeleniumFacadePattern
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── facade
│   │               └── ActionFacade.java        # The Facade Class (Wraps WebDriver)
│   │           └── pages
│   │               └── LoginPage.java           # Page Object using the Facade
│   ├── test
│   │   └── java
│   │       └── com
│   │           └── tests
│   │               └── FacadeLoginTest.java     # Test Class
├── pom.xml                                      # Dependencies
└── testng.xml                                   # Suite Configuration
⚙️ Implementation Details
The Facade Class (ActionFacade.java)
This class wraps standard Selenium commands with robustness (waits, logging, etc.).
```

Java

public class ActionFacade {
    private WebDriver driver;
    private WebDriverWait wait;

    public ActionFacade(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void doClick(By locator) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            driver.findElement(locator).click();
        } catch (Exception e) {
            System.out.println("Element not clickable: " + locator);
        }
    }

    public void doType(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(text);
    }
}
📦 Dependencies
Ensure your pom.xml includes:

selenium-java

testng

webdrivermanager

🏃‍♂️ How to Run
Using Maven
Run the tests via the command line:

Bash

mvn clean test
Using IDE (IntelliJ / Eclipse)
Open testng.xml or the specific Test class.

Right-click and select Run.

🤝 Contributing
Fork the repository.

Create your feature branch.

Implement new Facade methods (e.g., doScroll, doJavaScriptClick).

Submit a Pull Request.

📚 References
Facade Pattern - Refactoring Guru

Selenium WebDriver Documentation
