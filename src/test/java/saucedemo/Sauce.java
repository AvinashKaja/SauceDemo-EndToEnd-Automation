
//import java.util.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//import org.openqa.selenium.support.ui.Select;
//import org.testng.Assert;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//import org.openqa.selenium.JavascriptExecutor;
//
//public class Sauce {
//
//    WebDriver driver;
//
//    @BeforeTest
//    public void setup() throws InterruptedException {
//
//        FirefoxOptions options = new FirefoxOptions();
//
//        // Disable notifications (Firefox equivalent)
//        options.addPreference("dom.webnotifications.enabled", false);
//
//        driver = new FirefoxDriver(options);
//        driver.manage().window().maximize();
//
//        driver.get("https://www.saucedemo.com/");
//        Thread.sleep(3000);
//    }
//
//
//    @Test(priority = 1)
//    
//    public void loginTest() throws InterruptedException {
//
//        // 🔴 Step 1: Invalid Login (locked user)
//        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("login-button")).click();
//        Thread.sleep(3000);
//
//        // Verify error message
//        String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
//        Assert.assertTrue(errorMsg.contains("locked out"),
//                "Error message not displayed for invalid login");
//
//        System.out.println("✅ Invalid Login Verified");
//
//        Thread.sleep(3000);
//
//        // 🔁 Clear fields before next login
//        driver.findElement(By.id("user-name")).clear();
//        driver.findElement(By.id("password")).clear();
//        Thread.sleep(3000);
//
//        // 🟢 Step 2: Valid Login
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("login-button")).click();
//        Thread.sleep(3000);
//
//        // Verify redirect to inventory page
//        String currentURL = driver.getCurrentUrl();
//        Assert.assertTrue(currentURL.contains("inventory"),
//                "Login failed - Inventory page not loaded");
//
//        // Verify title
//        String title = driver.getTitle();
//        Assert.assertEquals(title, "Swag Labs");
//
//        System.out.println("✅ Valid Login Test Passed");
//    }
//
//    @Test(priority = 3)
//    public void addToCartTest() throws InterruptedException {
//
//        // Click "Add to cart" for Sauce Labs Backpack
//        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
//        Thread.sleep(3000);
//
//        // Verify cart badge count = 1
//        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
//        Assert.assertEquals(cartCount, "1", "Cart count is incorrect");
//        Thread.sleep(3000);
//
//        // Click cart icon
//        driver.findElement(By.className("shopping_cart_link")).click();
//        Thread.sleep(3000);
//
//        // Verify product name
//        String productName = driver.findElement(By.className("inventory_item_name")).getText();
//        Assert.assertEquals(productName, "Sauce Labs Backpack", "Product name mismatch");
//        Thread.sleep(3000);
//
//        // Verify product price
//        String price = driver.findElement(By.className("inventory_item_price")).getText();
//        Assert.assertEquals(price, "$29.99", "Product price mismatch");
//
//        System.out.println("✅ Add to Cart Test Passed");
//    }
//    @Test(priority = 4)
//    public void sortingTest() throws InterruptedException {
//
//        // Navigate to inventory page (more reliable than back)
//        driver.get("https://www.saucedemo.com/inventory.html");
//        Thread.sleep(3000);
//
//        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
//
//        Select dropdown = new Select(driver.findElement(By.className("product_sort_container")));
//
//        // Price low → high
//        dropdown.selectByVisibleText("Price (low to high)");
//        Thread.sleep(3000);
//
//        List<org.openqa.selenium.WebElement> priceElements =
//                driver.findElements(By.className("inventory_item_price"));
//
//        List<Double> prices = new ArrayList<>();
//
//        for (var e : priceElements) {
//            prices.add(Double.parseDouble(e.getText().replace("$", "")));
//        }
//
//        Assert.assertTrue(prices.get(0) <= prices.get(prices.size() - 1));
//
//        System.out.println("✅ Price sorting verified");
//
//        Thread.sleep(3000);
//
//        // Re-locate dropdown (safe)
//        dropdown = new Select(driver.findElement(By.className("product_sort_container")));
//
//        // Name A → Z
//        dropdown.selectByVisibleText("Name (A to Z)");
//        Thread.sleep(3000);
//
//        List<org.openqa.selenium.WebElement> nameElements =
//                driver.findElements(By.className("inventory_item_name"));
//
//        List<String> actualNames = new ArrayList<>();
//
//        for (var e : nameElements) {
//            actualNames.add(e.getText());
//        }
//
//        List<String> sortedNames = new ArrayList<>(actualNames);
//        sortedNames.sort(String::compareTo);
//
//        Assert.assertEquals(actualNames, sortedNames);
//
//        System.out.println("✅ Name sorting verified");
//    }
//    
//    
//    
//    
//    
//    @Test(priority = 5)
//    public void checkoutTest() throws InterruptedException {
//
//        // Go to inventory page
//        driver.get("https://www.saucedemo.com/inventory.html");
//        Thread.sleep(3000);
//
//
//        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
//        Thread.sleep(3000);
//
//        // Go to cart
//        driver.findElement(By.className("shopping_cart_link")).click();
//        Thread.sleep(3000);
//
//        // Click checkout
//        driver.findElement(By.id("checkout")).click();
//        Thread.sleep(3000);
//
//        // Fill details
//        driver.findElement(By.id("first-name")).sendKeys("Avinash");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("last-name")).sendKeys("Kaja");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("postal-code")).sendKeys("12345");
//        Thread.sleep(3000);
//
//        // Continue
//        driver.findElement(By.id("continue")).click();
//        Thread.sleep(3000);
//
//        // Verify Checkout Overview page
//        String overviewText = driver.findElement(By.className("title")).getText();
//        Assert.assertTrue(overviewText.contains("Checkout: Overview"),
//                "Not on overview page");
//
//        // Verify item count = 2
//        List<org.openqa.selenium.WebElement> items =
//                driver.findElements(By.className("cart_item"));
//        Assert.assertEquals(items.size(), 2, "Item count mismatch");
//
//        // Capture total price
//        String totalPrice = driver.findElement(By.className("summary_total_label")).getText();
//        System.out.println("💰 Total Price: " + totalPrice);
//
//        Thread.sleep(3000);
//
//        // Click Finish
//        driver.findElement(By.id("finish")).click();
//        Thread.sleep(3000);
//
//        // Verify success message
//        String successMsg = driver.findElement(By.className("complete-header")).getText();
//        Assert.assertTrue(successMsg.contains("Thank you for your order!"),
//                "Order not completed");
//
//        System.out.println("✅ Checkout Test Passed");
//        
//    } 
//        
//        @Test(priority = 6)
//        public void logoutTest() throws InterruptedException {
//
//            // Go back to inventory page (safe)
//            driver.get("https://www.saucedemo.com/inventory.html");
//            Thread.sleep(3000);
//
//            // Open burger menu
//            driver.findElement(By.id("react-burger-menu-btn")).click();
//            Thread.sleep(3000);
//
//            // Click Logout
//            driver.findElement(By.id("logout_sidebar_link")).click();
//            Thread.sleep(3000);
//
//            // Verify redirect to login page
//            String currentURL = driver.getCurrentUrl();
//            Assert.assertTrue(currentURL.contains("saucedemo.com"),
//                    "Logout failed - not redirected to login page");
//
//            // Verify login button visible
//            boolean loginButton = driver.findElement(By.id("login-button")).isDisplayed();
//            Assert.assertTrue(loginButton, "Login page not displayed");
//
//            System.out.println("✅ Logout Test Passed");
//        }
//        
//        
//    
//    @AfterTest
//    public void tearDown() throws InterruptedException {
//        Thread.sleep(3000);
//        driver.quit();
//    }
//}
//package saucedemo;
//
//import java.util.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//import org.openqa.selenium.support.ui.Select;
//import org.testng.Assert;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//import org.openqa.selenium.JavascriptExecutor;
//
//public class Sauce {
//
//    WebDriver driver;
//
//    @BeforeTest
//    public void setup() throws InterruptedException {
//
//        FirefoxOptions options = new FirefoxOptions();
//        options.addPreference("dom.webnotifications.enabled", false);
//
//        driver = new FirefoxDriver(options);
//        driver.manage().window().maximize();
//
//        driver.get("https://www.saucedemo.com/");
//        Thread.sleep(3000);
//    }
//
//    @Test(priority = 1)
//    public void loginTest() throws InterruptedException {
//
//        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("login-button")).click();
//        Thread.sleep(3000);
//
//        String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
//        Assert.assertTrue(errorMsg.contains("locked out"));
//
//        System.out.println("✅ Invalid Login Verified");
//
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("user-name")).clear();
//        driver.findElement(By.id("password")).clear();
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("login-button")).click();
//        Thread.sleep(3000);
//
//        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
//        Assert.assertEquals(driver.getTitle(), "Swag Labs");
//
//        System.out.println("✅ Valid Login Test Passed");
//    }
//
//    @Test(priority = 3)
//    public void addToCartTest() throws InterruptedException {
//
//        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
//        Thread.sleep(3000);
//
//        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
//        Assert.assertEquals(cartCount, "1");
//        Thread.sleep(3000);
//
//        driver.findElement(By.className("shopping_cart_link")).click();
//        Thread.sleep(3000);
//
//        String productName = driver.findElement(By.className("inventory_item_name")).getText();
//        Assert.assertEquals(productName, "Sauce Labs Backpack");
//        Thread.sleep(3000);
//
//        String price = driver.findElement(By.className("inventory_item_price")).getText();
//        Assert.assertEquals(price, "$29.99");
//
//        System.out.println("✅ Add to Cart Test Passed");
//    }
//
//    @Test(priority = 4)
//    public void sortingTest() throws InterruptedException {
//
//        driver.get("https://www.saucedemo.com/inventory.html");
//        Thread.sleep(3000);
//
//        Select dropdown = new Select(driver.findElement(By.className("product_sort_container")));
//
//        dropdown.selectByVisibleText("Price (low to high)");
//        Thread.sleep(3000);
//
//        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
//        List<Double> prices = new ArrayList<>();
//
//        for (WebElement e : priceElements) {
//            prices.add(Double.parseDouble(e.getText().replace("$", "")));
//        }
//
//        Assert.assertTrue(prices.get(0) <= prices.get(prices.size() - 1));
//
//        System.out.println("✅ Price sorting verified");
//
//        Thread.sleep(3000);
//
//        dropdown = new Select(driver.findElement(By.className("product_sort_container")));
//        dropdown.selectByVisibleText("Name (A to Z)");
//        Thread.sleep(3000);
//
//        List<WebElement> nameElements = driver.findElements(By.className("inventory_item_name"));
//        List<String> actualNames = new ArrayList<>();
//
//        for (WebElement e : nameElements) {
//            actualNames.add(e.getText());
//        }
//
//        List<String> sortedNames = new ArrayList<>(actualNames);
//        sortedNames.sort(String::compareTo);
//
//        Assert.assertEquals(actualNames, sortedNames);
//
//        System.out.println("✅ Name sorting verified");
//    }
//
//    @Test(priority = 5)
//    public void checkoutTest() throws InterruptedException {
//
//        driver.get("https://www.saucedemo.com/inventory.html");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
//        Thread.sleep(3000);
//
//        driver.findElement(By.className("shopping_cart_link")).click();
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("checkout")).click();
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("first-name")).sendKeys("Avinash");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("last-name")).sendKeys("Kaja");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("postal-code")).sendKeys("12345");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("continue")).click();
//        Thread.sleep(3000);
//
//        String overviewText = driver.findElement(By.className("title")).getText();
//        Assert.assertTrue(overviewText.contains("Checkout: Overview"));
//
//        List<WebElement> items = driver.findElements(By.className("cart_item"));
//        Assert.assertEquals(items.size(), 2);
//
//        String totalPrice = driver.findElement(By.className("summary_total_label")).getText();
//        System.out.println("💰 Total Price: " + totalPrice);
//
//        Thread.sleep(3000);
//
//        // 🔥 SCROLL ADDED HERE
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        WebElement finishBtn = driver.findElement(By.id("finish"));
//        js.executeScript("arguments[0].scrollIntoView(true);", finishBtn);
//
//        Thread.sleep(3000);
//
//        finishBtn.click();
//        Thread.sleep(3000);
//
//        String successMsg = driver.findElement(By.className("complete-header")).getText();
//        Assert.assertTrue(successMsg.contains("Thank you for your order!"));
//
//        System.out.println("✅ Checkout Test Passed");
//    }
//
//    @Test(priority = 6)
//    public void logoutTest() throws InterruptedException {
//
//        driver.get("https://www.saucedemo.com/inventory.html");
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("react-burger-menu-btn")).click();
//        Thread.sleep(3000);
//
//        driver.findElement(By.id("logout_sidebar_link")).click();
//        Thread.sleep(3000);
//
//        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
//
//        boolean loginButton = driver.findElement(By.id("login-button")).isDisplayed();
//        Assert.assertTrue(loginButton);
//
//        System.out.println("✅ Logout Test Passed");
//    }
//
//    @AfterTest
//    public void tearDown() throws InterruptedException {
//        Thread.sleep(3000);
//        driver.quit();
//    }
//}
package saucedemo;

import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

public class Sauce {

    WebDriver driver;

    @BeforeTest
    public void setup() throws InterruptedException {

        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("dom.webnotifications.enabled", false);

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
        Thread.sleep(3000);
    }

    @Test(priority = 1)
    public void loginTest() throws InterruptedException {

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        Thread.sleep(3000);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(3000);

        driver.findElement(By.id("login-button")).click();
        Thread.sleep(3000);

        String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(errorMsg.contains("locked out"));

        System.out.println("✅ Invalid Login Verified");

        Thread.sleep(3000);

        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("password")).clear();
        Thread.sleep(3000);

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        Thread.sleep(3000);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(3000);

        driver.findElement(By.id("login-button")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        Assert.assertEquals(driver.getTitle(), "Swag Labs");

        System.out.println("✅ Valid Login Test Passed");
    }

    @Test(priority = 3)
    public void addToCartTest() throws InterruptedException {

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Thread.sleep(3000);

        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(cartCount, "1");
        Thread.sleep(3000);

        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(3000);

        String productName = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(productName, "Sauce Labs Backpack");
        Thread.sleep(3000);

        String price = driver.findElement(By.className("inventory_item_price")).getText();
        Assert.assertEquals(price, "$29.99");

        System.out.println("✅ Add to Cart Test Passed");
    }

    @Test(priority = 4)
    public void sortingTest() throws InterruptedException {

        driver.get("https://www.saucedemo.com/inventory.html");
        Thread.sleep(3000);

        Select dropdown = new Select(driver.findElement(By.className("product_sort_container")));

        // Price sorting
        dropdown.selectByVisibleText("Price (low to high)");
        Thread.sleep(3000);

        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
        List<Double> prices = new ArrayList<>();

        for (WebElement e : priceElements) {
            prices.add(Double.parseDouble(e.getText().replace("$", "")));
        }

        // 🔥 Scroll to first & last product
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement firstProduct = priceElements.get(0);
        js.executeScript("arguments[0].scrollIntoView(true);", firstProduct);
        Thread.sleep(2000);

        WebElement lastProduct = priceElements.get(priceElements.size() - 1);
        js.executeScript("arguments[0].scrollIntoView(true);", lastProduct);
        Thread.sleep(2000);

        js.executeScript("window.scrollTo(0,0)");
        Thread.sleep(2000);

        Assert.assertTrue(prices.get(0) <= prices.get(prices.size() - 1));

        System.out.println("✅ Price sorting verified");

        Thread.sleep(3000);

        // Name sorting
        dropdown = new Select(driver.findElement(By.className("product_sort_container")));
        dropdown.selectByVisibleText("Name (A to Z)");
        Thread.sleep(3000);

        List<WebElement> nameElements = driver.findElements(By.className("inventory_item_name"));
        List<String> actualNames = new ArrayList<>();

        for (WebElement e : nameElements) {
            actualNames.add(e.getText());
        }

        List<String> sortedNames = new ArrayList<>(actualNames);
        sortedNames.sort(String::compareTo);

        Assert.assertEquals(actualNames, sortedNames);

        System.out.println("✅ Name sorting verified");
    }

    @Test(priority = 5)
    public void checkoutTest() throws InterruptedException {

        driver.get("https://www.saucedemo.com/inventory.html");
        Thread.sleep(3000);

        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        Thread.sleep(3000);

        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("checkout")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("first-name")).sendKeys("Avinash");
        Thread.sleep(3000);

        driver.findElement(By.id("last-name")).sendKeys("Kaja");
        Thread.sleep(3000);

        driver.findElement(By.id("postal-code")).sendKeys("12345");
        Thread.sleep(3000);

        driver.findElement(By.id("continue")).click();
        Thread.sleep(3000);

        String overviewText = driver.findElement(By.className("title")).getText();
        Assert.assertTrue(overviewText.contains("Checkout: Overview"));

        List<WebElement> items = driver.findElements(By.className("cart_item"));
        Assert.assertEquals(items.size(), 2);

        String totalPrice = driver.findElement(By.className("summary_total_label")).getText();
        System.out.println("💰 Total Price: " + totalPrice);

        Thread.sleep(3000);

        // 🔥 Scroll before clicking Finish
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement finishBtn = driver.findElement(By.id("finish"));
        js.executeScript("arguments[0].scrollIntoView(true);", finishBtn);

        Thread.sleep(3000);

        finishBtn.click();
        Thread.sleep(3000);

        String successMsg = driver.findElement(By.className("complete-header")).getText();
        Assert.assertTrue(successMsg.contains("Thank you for your order!"));

        System.out.println("✅ Checkout Test Passed");
    }

    @Test(priority = 6)
    public void logoutTest() throws InterruptedException {

        driver.get("https://www.saucedemo.com/inventory.html");
        Thread.sleep(3000);

        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("logout_sidebar_link")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));

        boolean loginButton = driver.findElement(By.id("login-button")).isDisplayed();
        Assert.assertTrue(loginButton);

        System.out.println("✅ Logout Test Passed");
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}