# Instamo-Browser-Automation
Instamo Browser Automation test.

------------
This project uses Java 21, Selenium, and Maven to test the User Registration flow.

**Local Configuration**

Due to specific environment requirements, this project uses a manual driver path:

Driver Path: F:/Programming/Instamo/InstamoScript/drivers/msedgedriver.exe

Local Files: HTML files must be located in F:/Programming/Instamo/

------------
**Dependencies**

Managed via pom.xml:

Selenium-Java 4.28.0: Core automation library.

WebDriverManager: Included for fallback/compatibility.

------------
**Running the Test**

Ensure the Edge browser version matches the msedgedriver.exe version.

Run the RegistrationTest class.

The test validates:

Positive Case: Redirect to success.html on valid input.

Negative Case: Redirect to error.html on restricted email input.
