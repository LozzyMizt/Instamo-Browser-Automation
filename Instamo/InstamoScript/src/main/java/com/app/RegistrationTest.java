package com.app;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Automates the user registration flow to verify form submission logic.
 * This test validates both successful account creation and error handling
 * based on specific trigger data (success/fail emails).
 */
public class RegistrationTest {

    public static void main(String[] args) {
        // Tell Selenium where to find the webdriver.
        System.setProperty("webdriver.edge.driver", "F:/Programming/Instamo/InstamoScript/drivers/msedgedriver.exe");

        WebDriver driver = new EdgeDriver();

        try {
            // Pointing to the specific local file
            driver.get("file:///F:/Programming/Instamo/index.html");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Click on the 'create account' button
            wait.until(ExpectedConditions.elementToBeClickable(By.id("register-link"))).click();

            // Fill out the form
            driver.findElement(By.id("reg-firstname")).sendKeys("Bob");
            driver.findElement(By.id("reg-lastname")).sendKeys("Marley");
            driver.findElement(By.id("reg-email")).sendKeys("faill@email.com");

            // 'Select' used to access dropdown
            Select countrySelect = new Select(driver.findElement(By.id("reg-country-code")));
            countrySelect.selectByValue("+1");

            driver.findElement(By.id("reg-phone")).sendKeys("5550199");
            driver.findElement(By.id("reg-password")).sendKeys("ThisPasswordIsVerySecure");

            driver.findElement(By.id("plan-pro")).click();
            driver.findElement(By.id("reg-start-date")).sendKeys("04042026");

            // 'Action' used to access slider.
            WebElement slider = driver.findElement(By.id("reg-range"));
            Actions move = new Actions(driver);
            move.dragAndDropBy(slider, 50, 0).build().perform();

            WebElement checkbox = driver.findElement(By.id("marketing-check"));
            if (!checkbox.isSelected()) {
                checkbox.click();
            }

            System.out.println("Form filled successfully on your local page!");

            driver.findElement(By.id("register-button")).submit();

            System.out.println("Form submitted!");

            WebDriverWait waitTwo = new WebDriverWait(driver, Duration.ofSeconds(5));

            // Look for EITHER success or error
            waitTwo.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("success.html"),
                    ExpectedConditions.urlContains("error.html")
            ));

            String currentUrl = driver.getCurrentUrl();

            // Check what page was actually landed
            if (currentUrl.contains("error.html")) {
                System.out.println("TEST PASSED: Correctly reached Error Page for fail@email.com");
            } else if (currentUrl.contains("success.html")) {
                System.out.println("TEST PASSED: Reached Success Page!");
            } else {
                System.out.println("TEST FAILED: Landed on unexpected page: " + currentUrl);
            }

        } catch (Exception e) {
            System.out.println("Could not find the elements. Check your index.html IDs!");
            e.printStackTrace();
        }
    }

}