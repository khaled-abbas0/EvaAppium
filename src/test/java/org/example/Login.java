package org.example;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Login {

    private final AndroidDriver<MobileElement> driver;

    By country = By.id("com.androidsample.generalstore:id/spinnerCountry");
    By nameField = By.id("com.androidsample.generalstore:id/nameField");
    By maleGender = By.id("com.androidsample.generalstore:id/radioMale");
    By buttonClick = By.id("com.androidsample.generalstore:id/btnLetsShop");
    public Login(AndroidDriver<MobileElement> driver) {
        this.driver = driver;
    }

    public void performLogin () {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(country));
        driver.findElement(country).click();
        driver.findElementByAndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Egypt\"));"
        ).click();

      driver.findElement(nameField).sendKeys("Khaled");
      driver.findElement(maleGender).click();
      driver.findElement(buttonClick).click();
    }

}
