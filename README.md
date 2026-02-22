# 🚀 Robust Web Test Automation Framework (TAF)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-FF7F00?style=for-the-badge&logo=testng&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Allure](https://img.shields.io/badge/Allure_Report-FFCA28?style=for-the-badge&logo=allure&logoColor=black)

A powerful, scalable, and highly maintainable Test Automation Framework built from scratch. Designed with **Clean Architecture** principles to handle modern web applications efficiently.

---

## ✨ Key Features Highlight

* 🏗️ **Clean Architecture:** Strict separation of concerns (Drivers, Actions, Utils, Reports, Tests).
* 🎧 **Global TestNG Listeners:** Fully automated setup, execution tracking, and teardown using `META-INF/services` (Zero cluttered annotations in test classes).
* 📊 **Advanced Allure Reporting:** Auto-generated interactive reports featuring:
    * Environment details (OS, Java Version, Browser, Base URL).
    * Step-by-step action logging.
* 📸 **Automated Media Managers:** * **Video Recording:** Records full test execution automatically.
    * **Screenshots on Failure:** Captures full-page screenshots specifically on test failures (`Broken` or `Failed`) and attaches them directly to the Allure Report.
* ⚙️ **Dynamic Configuration:** Centralized `.properties` readers for handling multiple environments and browsers smoothly.

---

## 📂 Project Structure

```text
📦 TAF (Core Layer)
 ┣ 📂 src/main/java/com/CoreLayerTAF
 ┃ ┣ 📂 drivers           # WebDriver initialization & ThreadLocal handling
 ┃ ┣ 📂 Listeners         # TestNG execution and test listeners
 ┃ ┣ 📂 Media             # Video Recording & Screenshots managers
 ┃ ┗ 📂 utils             # Actions (Browser/Element), File/OS Utils, Reports Gen
 ┣ 📂 src/test/java/com/CoreLayerTAF
 ┃ ┗ 📂 tests             # Test classes (BaseTest & Scenarios)
 ┣ 📂 src/main/resources
 ┃ ┣ 📂 META-INF.services # Global listener configurations
 ┃ ┗ 📜 *.properties      # Environment, Browser, and Log configurations
 ┗ 📜 testng.xml          # Main execution suite
```
## 🛠️ Prerequisites
Before you begin, ensure you have met the following requirements:

JDK 11+ installed.

Maven installed and configured.

Your favorite IDE (IntelliJ IDEA / Eclipse).

## 🚀 How to Run the Tests
Option 1: Using IDE (TestNG XML)
Navigate to the root directory.

Right-click on testng.xml.

Select Run '...\testng.xml'.

Option 2: Using Maven Command Line
Open your terminal and run:

Bash
mvn clean test


## 📊 Viewing the Allure Report
The framework is configured to build and open the Allure report automatically upon test suite completion.

If you need to open it manually, navigate to:
test-output/reports/index.html and open it in your preferred browser.

Report Sneak Peek:
🟢 Passed Tests: Clean logs of all interactions.

🟡/🔴 Failed/Broken Tests: Includes exact exception, Full-page Screenshot 📎, and Execution Video 🎥


🤝 Let's Connect!
I am always open to feedback, discussions, and networking.
"Quality is not an act, it is a habit."
