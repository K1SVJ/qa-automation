package ru.netology;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderCardTest {
    private WebDriver driver;

    @BeforeAll
    public static void setupAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void shouldSubmitOrderFormSuccessfully() {
        driver.get("http://localhost:9999");

        // Заполняем форму
        driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Иван Иванов");
        driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("+79999999999");


        driver.findElement(By.cssSelector(".checkbox__box")).click();

        driver.findElement(By.cssSelector("button")).click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        var success = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test-id='order-success']")
        ));

        assertTrue(success.isDisplayed());
    }
}