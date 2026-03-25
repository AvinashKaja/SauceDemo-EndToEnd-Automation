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

public class SauceLabsAutomation {

    WebDriver driver;
    @BeforeTest
    public void setup() throws InterruptedException {

        // Setup Firefox browser
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("dom.webnotifications.enabled", false);

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
        Thread.sleep(3000);
    }

    @Test(priority = 1)
    public void loginTest() throws InterruptedException {
        // Invalid login
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        Thread.sleep(2000);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(2000);
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(3000);

        String errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(errorMsg.contains("locked out"));
        System.out.println("Invalid login verified");

        // Clear fields
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("password")).clear();
        Thread.sleep(2000);

        // Valid login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        Thread.sleep(2000);

        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(2000);

        driver.findElement(By.id("login-button")).click();
        Thread.sleep(3000);
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        System.out.println("Valid login successful");
    }
    
    

    @Test(priority = 2)
    public void addToCartTest() throws InterruptedException {

        // Add product
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Thread.sleep(3000);

        // Verify cart count
        String count = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(count, "1");

        // Open cart
        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(3000);

        // Verify product
        String name = driver.findElement(By.className("inventory_item_name")).getText();
        Assert.assertEquals(name, "Sauce Labs Backpack");

        String price = driver.findElement(By.className("inventory_item_price")).getText();
        Assert.assertEquals(price, "$29.99");

        System.out.println("Add to cart test passed");
    }

    @Test(priority = 3)
    public void sortingTest() throws InterruptedException {

        driver.get("https://www.saucedemo.com/inventory.html");
        Thread.sleep(3000);

        Select dropdown = new Select(driver.findElement(By.className("product_sort_container")));
        dropdown.selectByVisibleText("Price (low to high)");
        Thread.sleep(3000);

        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
        List<Double> prices = new ArrayList<>();

        for (WebElement e : priceElements) {
            prices.add(Double.parseDouble(e.getText().replace("$", "")));
        }

        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement firstProduct = priceElements.get(0);
        js.executeScript("arguments[0].scrollIntoView(true);", firstProduct);
        Thread.sleep(2000);

        WebElement lastProduct = priceElements.get(priceElements.size() - 1);
        js.executeScript("arguments[0].scrollIntoView(true);", lastProduct);
        Thread.sleep(2000);

        js.executeScript("arguments[0].scrollIntoView(true);", firstProduct);
        Thread.sleep(2000);

        Assert.assertTrue(prices.get(0) <= prices.get(prices.size() - 1));
        System.out.println("Price sorting verified");

        dropdown = new Select(driver.findElement(By.className("product_sort_container")));
        dropdown.selectByVisibleText("Name (A to Z)");
        Thread.sleep(3000);

        List<WebElement> nameElements = driver.findElements(By.className("inventory_item_name"));
        List<String> names = new ArrayList<>();

        for (WebElement e : nameElements) {
            names.add(e.getText());
        }

        List<String> sorted = new ArrayList<>(names);
        Collections.sort(sorted);

        Assert.assertEquals(names, sorted);
        System.out.println("Name sorting verified");
    }

    @Test(priority = 4)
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
        driver.findElement(By.id("last-name")).sendKeys("Kaja");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        Thread.sleep(3000);

        driver.findElement(By.id("continue")).click();
        Thread.sleep(3000);

        String title = driver.findElement(By.className("title")).getText();
        Assert.assertTrue(title.contains("Overview"));

        String total = driver.findElement(By.className("summary_total_label")).getText();
        System.out.println("Total Price: " + total);

        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement finishBtn = driver.findElement(By.id("finish"));
        js.executeScript("arguments[0].scrollIntoView(true);", finishBtn);

        Thread.sleep(2000);

        finishBtn.click();
        Thread.sleep(3000);

        String msg = driver.findElement(By.className("complete-header")).getText();
        Assert.assertTrue(msg.contains("Thank you"));

        System.out.println("Checkout completed");
    }

    @Test(priority = 5)
    public void logoutTest() throws InterruptedException {

        driver.get("https://www.saucedemo.com/inventory.html");
        Thread.sleep(3000);

        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("logout_sidebar_link")).click();
        Thread.sleep(3000);

        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());

        System.out.println("Logout successful");
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}





































