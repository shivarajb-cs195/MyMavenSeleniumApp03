package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;

public class App {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        Actions actions = new Actions(driver);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Open first website
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(3000);

        // Open AutomationExercise products page
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://automationexercise.com/products");
        Thread.sleep(3000);

        // Product 4
        WebElement product4 = driver.findElement(By.cssSelector("[data-product-id='4']"));
        actions.moveToElement(product4).perform();
        js.executeScript("arguments[0].click();", product4);
        Thread.sleep(2000);
        driver.findElement(By.cssSelector(".btn.btn-success.close-modal.btn-block")).click();

        // Product 5
        WebElement product5 = driver.findElement(By.cssSelector("[data-product-id='5']"));
        actions.moveToElement(product5).perform();
        js.executeScript("arguments[0].click();", product5);
        Thread.sleep(2000);
        driver.findElement(By.cssSelector(".btn.btn-success.close-modal.btn-block")).click();

        // Product 6
        WebElement product6 = driver.findElement(By.cssSelector("[data-product-id='6']"));
        actions.moveToElement(product6).perform();
        js.executeScript("arguments[0].click();", product6);
        Thread.sleep(2000);
        driver.findElement(By.cssSelector(".btn.btn-success.close-modal.btn-block")).click();

        // View cart
        driver.get("https://automationexercise.com/view_cart");

        // Refresh
        driver.navigate().refresh();

        // Open third site
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://practicetestautomation.com/");

        Thread.sleep(10000);

        driver.quit();
    }
}
