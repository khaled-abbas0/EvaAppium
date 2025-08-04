package org.example;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;

public class AppTest {

    public AndroidDriver<MobileElement> driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("app", "E:\\Studies\\Khaled\\AppiumTask\\apps\\General-Store.apk");
        driver = new AndroidDriver<>(new URL("http://127.0.0.1:4723"), caps);
    }

    @Test
    public void beginTest() {
        Login loginObj = new Login(driver);
        loginObj.performLogin();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
