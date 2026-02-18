package com.app;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class LiveSiteTest {
    public static void main(String[] args) {

        System.setProperty("webdriver.edge.driver", "F:/Programming/Instamo/InstamoScript/drivers/msedgedriver.exe");

        WebDriver driver = new EdgeDriver();

        try {
            driver.get("https://the-internet.herokuapp.com/login");

            driver.findElement(By.id("username")).sendKeys("tomsmith");

            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

            driver.findElement(By.cssSelector("button.radius")).click();

            String pageText = driver.findElement(By.id("flash")).getText();
            System.out.println("Login Status: " + pageText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}