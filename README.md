# E-Commerce QA Automation Framework

![Java](https://img.shields.io/badge/Java-11-blue.svg)
![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.9.0-orange.svg)
![Maven](https://img.shields.io/badge/Maven-3.8+-yellow.svg)
![Allure](https://img.shields.io/badge/Allure-Reports-brightgreen.svg)

A complete, production-grade, industry-level QA Automation project for an E-Commerce Web Application using Java, Selenium WebDriver, TestNG, Maven, and Allure Reports. It uses the Page Object Model (POM) design pattern with a robust data-driven approach using Apache POI.

## Table of Contents
- [Tech Stack](#tech-stack)
- [Folder Structure](#folder-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Test Coverage](#test-coverage)
- [Configuration](#configuration)
- [Contributing](#contributing)
- [License](#license)

## Tech Stack
| Technology | Version | Description |
|---|---|---|
| Java | 11 | Programming Language |
| Selenium | 4.18.1 | Browser Automation |
| TestNG | 7.9.0 | Testing Framework |
| Maven | 3.8+ | Build & Dependency Management |
| WebDriverManager | 5.8.0 | Automatic Driver Management |
| Apache POI | 5.2.5 | Excel Data-Driven Testing |
| Log4j2 | 2.23.1 | Logging |
| Allure | 2.26.0 | Test Reporting |

## Folder Structure
```text
ecommerce-selenium-testing/
│
├── src/
│   ├── main/
│   │   └── java/com/ecommerce/
│   │       ├── base/
│   │       ├── config/
│   │       ├── pages/
│   │       └── utils/
│   └── test/
│       ├── java/com/ecommerce/tests/
│       └── resources/
│           ├── testdata/
│           ├── config.properties
│           └── log4j2.xml
├── screenshots/
├── reports/
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## Prerequisites
- Java 11 or higher
- Maven 3.8 or higher
- Chrome Browser

## Setup Instructions
1. Clone the repository
   ```bash
   git clone https://github.com/Shree-001/ecommerce-selenium-testing.git
   ```
2. Create `config.properties` inside `src/test/resources/` (See Configuration section).
3. Fill in your valid credentials in `config.properties`.
4. Run the test suite:
   ```bash
   mvn clean test
   ```
5. View Allure Reports:
   ```bash
   allure serve target/allure-results
   ```

## Test Coverage
| Test Class | Number of Tests | Description |
|---|---|---|
| `LoginTest` | 5 | Valid/invalid login, empty fields, logout, data-driven login. |
| `RegisterTest` | 4 | Registration success, duplicate check, validation. |
| `ProductSearchTest` | 5 | Valid/invalid searches, category filtering, product details. |
| `CartTest` | 5 | Add/remove products, quantity checks, empty cart flow. |
| `CheckoutTest` | 4 | Complete checkout flow, login requirements, order comments. |
| `WishlistTest` | 4 | Wishlist tracking simulation via cart. |

## Configuration
Create `src/test/resources/config.properties` file with the underlying template (do NOT commit this file as it contains sensitive data):
```properties
base.url=https://automationexercise.com
browser=chrome
implicit.wait=10
explicit.wait=15
username=***
password=***
headless=false
```

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
MIT
