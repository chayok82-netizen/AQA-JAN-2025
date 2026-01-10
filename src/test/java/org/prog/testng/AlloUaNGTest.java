package org.prog.testng;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;




//TODO: create separate test-ng.xml file with this class only
//TODO: move your selenium test to this class
//TODO: Add assertion that goods name is not null
//TODO: Add assertion that goods name has > 0 length

public class AlloUaNGTest {

    private WebDriver driver;
    private WebDriverWait wait;



    @BeforeClass
    public void beforeAllo() {
    driver = new FirefoxDriver();
        driver.manage().window().maximize();
    wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        System.out.println(">>>>>>>>>>ALLO.START");
    }

    @AfterClass
    public void afterAllo() {
    driver.quit();

        System.out.println(">>>>>>>>>>ALLO.END");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Test!<<<<<<<<<<<<<<<<<<<<");
    }
    @Test
    public void testFirstPhoneName() {
        driver.get("https://allo.ua/");

        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("search-form__input"))
        );

        searchInput.sendKeys("xiaomi");
        searchInput.sendKeys(Keys.ENTER);

        // Ждём появления списка товаров
        WebElement firstPhoneTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("a.product-item__title")
                )
        );

        String goodsName = firstPhoneTitle.getText();
        System.out.println("1st phone: " + goodsName);

        Assert.assertNotNull(goodsName, "Goods name must not be null");
        Assert.assertTrue(goodsName.length() > 0, "Goods name must not be empty");
    }



    @AfterMethod
    public void afterMethod() {
        System.out.println("Test!<<<<<<<<<<<<<<<<<<<<");
    }

    @Test
    public void ngTest1() {
        System.out.println("Hello Allo UA Test! 5");
    }

    @Test
    public void ngTest2() {
        System.out.println("Hello Allo UA Test 1!");
    }

    @Test
    public void ngTest3() {
        System.out.println("Hello Allo UA Test 2!");
    }

    @Test
    public void ngTest4() {
        System.out.println("Hello Allo UA Test 3!");
    }

    @Test
    public void ngTest5() {
        System.out.println("Hello Allo UA Test! 4");
    }
}
