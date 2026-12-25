# OrangeHRM Test Automation

Automated UI testing for the [OrangeHRM Demo](https://opensource-demo.orangehrmlive.com/) using **Java, Selenium WebDriver, and TestNG**, following the **Page Object Model (POM)** design pattern.

The project covers major application modules, including Authentication, Employee Management, Recruitment, Leave, Claims, and Buzz.

## Tech Stack

- Java 25
- Selenium WebDriver 4.55.0
- TestNG 7.10.2
- Maven
- Jackson Databind 2.18.2
- Page Object Model (POM)

## Project Structure

```text
OrangeHRM/
├── pom.xml
├── testng.xml
├── screenshots/
└── src/
    ├── main/java/org/example/pages/
    │   ├── BasePage.java
    │   ├── auth/
    │   ├── people/
    │   ├── requests/
    │   └── social/
    └── test/
        ├── java/
        │   ├── listeners/
        │   ├── tests/
        │   │   ├── auth/
        │   │   ├── people/
        │   │   ├── requests/
        │   │   └── social/
        │   └── utils/
        └── resources/testdata/
```

## Test Coverage

The project includes **59 test methods**, resulting in **116 test executions per browser run** through data-driven testing.

| Module | Test Scenarios |
|---|---|
| Authentication | Login, Logout, Dashboard |
| People | User Management, PIM, My Info, Recruitment |
| Requests | Assign Leave, Claims |
| Social | Buzz Posts, Likes, Comments, Editing, Deletion |

## Key Features

- **Page Object Model:** Separates page interactions from test logic using reusable page classes.
- **Cross-Browser Testing:** Supports Chrome, Firefox, and Edge.
- **Data-Driven Testing:** Uses JSON test data with TestNG DataProviders.
- **Explicit Waits:** Handles dynamic elements and page loading.
- **Authenticated Test Setup:** Reuses login setup for tests requiring an authenticated session.
- **Failure Screenshots:** Automatically captures screenshots when tests fail using a custom TestNG listener.

## Test Data

JSON files provide multiple test scenarios, including:

- Valid and invalid leave requests.
- Valid and invalid claim creation.
- Different claim search criteria.
- Invalid candidate data.

## Test Reports & Screenshots

- Screenshots are automatically captured for failed tests.
- Each screenshot includes the test method name and a timestamp.
- Screenshots are saved in the `screenshots/` directory.

## Running the Tests

### Prerequisites

- JDK 25
- Maven
- Chrome, Firefox, or Edge
- Internet connection

Selenium Manager handles browser driver setup automatically.

### Execution

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download the required dependencies.
4. Run `testng.xml` to execute the test suite.

