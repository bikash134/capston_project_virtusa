# Capstone Selenium Project - SauceDemo Test Automation

A Maven-based Selenium + TestNG test automation project using the **Page Object Model (POM)** design pattern.

## 🧪 Test Cases Covered

| TC # | Description | Type |
|------|-------------|------|
| TC_01 | Launch URL and verify page title | Positive |
| TC_02 | Login with valid credentials | Positive |
| TC_03 | Login with invalid credentials | Negative |
| TC_05 | Verify navigation to inventory page after login (title assertion) | Positive |
| TC_06 | Verify user stays on login page after invalid login | Negative |

## 📁 Project Structure

```
CapstoneSeleniumProject/
├── src/test/java/
│   ├── base/
│   │   └── BaseTest.java         # @BeforeSuite / @AfterSuite setup
│   ├── pages/
│   │   ├── LoginPage.java        # POM - Login page elements & actions
│   │   └── InventoryPage.java    # POM - Inventory page elements & actions
│   ├── tests/
│   │   └── LoginTest.java        # Test cases
│   └── utils/
│       └── GenericFunctions.java # Screenshot capture & helper methods
├── screenshots/                  # Auto-generated screenshots
├── testng.xml                    # Test suite with parameters
├── pom.xml                       # Maven dependencies
└── README.md
```

## ⚙️ Prerequisites

- Java JDK 17+
- Maven 3.6+
- Google Chrome browser

## 🚀 How to Run

### Clone the repo
```bash
git clone <your-repo-url>
cd CapstoneSeleniumProject
```

### Run all tests
```bash
mvn test
```

### Run with specific testng.xml
```bash
mvn test "-DsuiteXmlFile=testng.xml"
```

## 🔧 Key Concepts Used

- **Page Object Model (POM)** - Separate page classes for LoginPage and InventoryPage
- **@BeforeSuite** - URL initialized once at suite level in BaseTest
- **TestNG Parameters** - Credentials read from `testng.xml` via `@Parameters`
- **WebDriverManager** - Auto-manages ChromeDriver (no manual driver download needed)
- **Generic Functions** - Screenshot capture utility in `GenericFunctions.java`
- **TestNG Assertions** - `Assert.assertEquals` and `Assert.assertTrue` for validations

## 📸 Screenshots

Screenshots are automatically captured after each test and saved to the `screenshots/` folder.

## 🌿 Branch

This project is implemented on the `CaseStudy_Intermediate` branch.
