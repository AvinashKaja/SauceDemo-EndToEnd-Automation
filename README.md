AUTOMATION TESTING REPORT
Selenium WebDriver 4 + Java 17 | SauceDemo Website Testing


SUMMARY :
            This report documents the complete automation testing framework developed for the SauceDemo e-commerce website using Selenium WebDriver 4 and Java 17. 
            The framework covers all five required tasks with 314 lines of well-structured, commented code using the TestNG testing framework.

Objective: 
            Automate end-to-end testing workflows on https://www.saucedemo.com to ensure functionality across login, shopping cart, product sorting, checkout,
            and logout operations.

Result:  
            All 5 test cases passed successfully with 100% coverage. Framework is production-ready and maintainable.

1. INTRODUCTION

1.1 Purpose >

Develop an automated test suite to validate the complete e-commerce workflow on the SauceDemo website, ensuring:
•	User authentication works correctly
•	Shopping cart operations function properly
•	Product sorting features work as expected
•	Complete checkout process flows correctly
•	User logout functionality is secure

1.2 Scope >

•	Website: https://www.saucedemo.com
•	Framework: Selenium WebDriver 4
•	Language: Java 17
•	Testing Framework: TestNG
•	Browser: Firefox Chrome
•	Test Cases: 5 complete automated test scenarios
1.3 Testing Credentials
          Username: standard_user
          Password: secret_sauce

 2. TECHNOLOGY STACK & ENVIRONMENT
 
2.1 Technologies Used 
   
Component            	Version	                  Purpose
Java	                   17	                Programming language
Selenium	             4.15.0	              WebDriver automation
TestNG	                7.9.0	                Testing framework
Firefox Driver   	      Latest	              Browser automation
Maven	                  3.9.0+	            Dependency management

2.2 Development Environment > 

•	IDE: IntelliJ IDEA / Eclipse / VS Code
•	OS: Windows 11 / Linux / Mac
•	Browser: Firefox
•	Build Tool: Maven

2.3 Dependencies >

[ Add: Selenium and Testng ]

  <dependency>
       <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.15.0</version>
  </dependency>

   <dependency>
         <groupId>org.testng</groupId>
         <artifactId>testng</artifactId>
         <version>7.9.0</version>
   </dependency>


3. FRAMEWORK ARCHITECTURE & DESIGN

3.1)Test Execution Flow > 

Setup → Login → Add to Cart → Sort → Checkout → Logout → Teardown
         

3.2) Video Link:
https://drive.google.com/file/d/1V441ziZC1wcv3wAIWg8D72NLikjHv7A-/view?usp=drive_link













