
package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class LoginTest {

    public static void main(String[] args) throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            // Open demo login page
            driver.get("https://the-internet.herokuapp.com/login");

            // Enter username
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")));

            username.sendKeys("tomsmith");

            // Enter invalid password
            driver.findElement(By.id("password"))
                    .sendKeys("wrongpassword123");

            // Click Login
            driver.findElement(
                    By.cssSelector("button[type='submit']")).click();

            // Verify invalid credentials message
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("flash")));

            String result = message.getText();

            System.out.println("Login Response: " + result);

            if (result.toLowerCase().contains("invalid")) {
                System.out.println(
                        "PASS: Invalid credentials handled successfully!");
            } else {
                System.out.println("FAIL: Unexpected login response.");
            }

            // Capture screenshot
            Path folder = Path.of("screenshots");
            Files.createDirectories(folder);

            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(
                    screenshot.toPath(),
                    folder.resolve("InvalidCredentials.png"),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved successfully!");

        } finally {
            driver.quit();
        }
    }
}
