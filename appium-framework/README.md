# Mobile Automation Framework — Android + Appium

## Tech Stack
| Tool            | Version   | Purpose                    |
|-----------------|-----------|----------------------------|
| Java            | 11+       | Language                   |
| Maven           | 3.8+      | Build & dependency manager |
| Appium          | 2.x       | Mobile automation server   |
| UIAutomator2    | Latest    | Android driver             |
| TestNG          | 7.8       | Test runner + parallel exec|
| ExtentReports   | 5.x       | HTML reporting             |
| Apache POI      | 5.x       | Excel data-driven testing  |
| Log4j2          | 2.x       | Logging                    |
| Jenkins         | LTS       | CI/CD                      |

## Project Structure
```
appium-android-framework/
├── pom.xml                              ← Maven dependencies
├── Jenkinsfile                          ← CI/CD pipeline
├── src/
│   ├── main/java/com/mobileautomation/
│   │   ├── base/
│   │   │   ├── BasePage.java            ← Parent of all Page Objects
│   │   │   ├── BaseTest.java            ← TestNG lifecycle (@Before/@After)
│   │   │   └── DriverManager.java       ← ThreadLocal driver for parallel runs
│   │   ├── config/
│   │   │   └── ConfigManager.java       ← Reads .properties + devices.json
│   │   ├── pages/
│   │   │   ├── LoginPage.java           ← Page Object: Login screen
│   │   │   ├── HomePage.java            ← Page Object: Home screen
│   │   │   ├── ProductsPage.java
│   │   │   ├── ProductDetailsPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutPage.java
│   │   │   ├── ProfilePage.java
│   │   │   └── RegisterPage.java
│   │   ├── utils/
│   │   │   ├── ExcelUtil.java           ← Data-driven: reads .xlsx
│   │   │   └── ScreenshotUtil.java      ← Auto-screenshot on failure
│   │   └── listeners/
│   │       └── ExtentReportListener.java ← Auto HTML report via TestNG listener
│   └── test/
│       ├── java/com/mobileautomation/tests/
│       │   ├── LoginTest.java           ← 5 login test cases incl. data-driven
│       │   ├── HomeTest.java
│       │   └── ProductTest.java
│       └── resources/
│           ├── configs/
│           │   ├── config-dev.properties
│           │   ├── config-ci.properties
│           │   ├── devices.json         ← Multi-device config
│           │   ├── testng-parallel.xml  ← Parallel on 2 devices
│           │   └── testng-smoke.xml     ← Quick smoke run
│           └── testdata/
│               └── login_data.xlsx      ← Excel test data
```

## Prerequisites
1. Java JDK 11+
2. Maven 3.8+
3. Node.js 16+ (`npm install -g appium`)
4. Appium 2.x (`appium driver install uiautomator2`)
5. Android Studio + Android SDK
6. AVD (emulator) or physical device with USB debugging ON
7. Set ANDROID_HOME and JAVA_HOME environment variables

## Run Locally

### 1. Start Appium server
```bash
appium --address 127.0.0.1 --port 4723
```

### 2. Start Android Emulator
```bash
emulator -avd Pixel_6_API_33
# or connect a physical device via USB
adb devices   # verify device is listed
```

### 3. Update app path
Edit `config-dev.properties`:
```
app.path=path/to/your/app.apk
```

### 4. Run smoke tests (single device)
```bash
mvn test -Denv=dev -Dsurefire.suiteXmlFiles=src/test/resources/configs/testng-smoke.xml
```

### 5. Run parallel tests (2 devices)
```bash
mvn test -Denv=dev -Dsurefire.suiteXmlFiles=src/test/resources/configs/testng-parallel.xml
```

### 6. Run specific test group
```bash
mvn test -Dgroups=smoke
```

## View Report
Open `reports/ExtentReport-dev.html` in any browser.

## Jenkins Setup
1. Install plugins: Maven Integration, HTML Publisher, JUnit
2. Create Pipeline job → point to this repo
3. Use `Jenkinsfile` at root
4. Configure JAVA_HOME, MAVEN_HOME, ANDROID_HOME on Jenkins agent
