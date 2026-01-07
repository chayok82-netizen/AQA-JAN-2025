package org.prog;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;





//TODO: go to allo.ua
//TODO: search for ANY PHONE
//TODO: print phone name for 1st phone in search
//TODO: For example: Apple iPhone 16 Pro Max 256GB Desert Titanium (MYWX3)



public class SeleniumHomeWork {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        driver.get("https://allo.ua/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Поле поиска
        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("search-form__input"))
        );

        searchInput.sendKeys("xiaomi");
        searchInput.sendKeys(Keys.ENTER);

        // Ждём появления первого товара
        WebElement firstPhoneTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//div[@class='product-card__title'])[1]")
                )
        );

        System.out.println("1st phone: " + firstPhoneTitle.getText());

        Thread.sleep(2000);
        driver.quit();
    }
}