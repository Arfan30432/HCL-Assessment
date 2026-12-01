package org.example;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.time.Duration;
public class LoginCredentials {
    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://github.com/login");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("login_field")));
            username.sendKeys("invaliduser12345");
            driver.findElement(By.id("password")).sendKeys("wrongpassword123");
            driver.findElement(By.name("commit")).click();
            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("js-flash-container")));
            String result = message.getText();
            File folder = new File("./Screenshots");
            folder.mkdir();
            TakesScreenshot ts = (TakesScreenshot) driver;
            File file = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(file,
                    new File("./Screenshots/GitHub_InvalidCredentials.png"));
            System.out.println("Screenshot saved successfully!");
        } finally {
            driver.quit();
        }
    }
}