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
//TODO: For example: Apple iPhone 16 Pro Max 256GB Desert Titanium (MYWX3)package org.prog



public class SeleniumHomeWork {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        driver.get("https://allo.ua/");
        Thread.sleep(1000);

        // Закрываем окно cookies
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement acceptBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("///html/body/div/div[1]/div/div[1]/div[2]/svg/path[1]")
                    )
            );
            acceptBtn.click();
            Thread.sleep(500);
        } catch (Exception ignored) {}

        // Поле поиска
        WebElement searchInput = driver.findElement(By.xpath("//input[@name='q']"));
        Thread.sleep(500);

        for (char c : "xiaomi".toCharArray()) {
            searchInput.sendKeys(String.valueOf(c));
            Thread.sleep(200);
        }

        searchInput.sendKeys(Keys.ENTER);

        // Ждём появления результатов
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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