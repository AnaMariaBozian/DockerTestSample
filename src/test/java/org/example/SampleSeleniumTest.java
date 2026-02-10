package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

import static org.testng.Assert.assertEquals;

public class SampleSeleniumTest {

    private WebDriver driver;

    @BeforeClass
    public void setup() throws MalformedURLException {
        ChromeOptions options = new ChromeOptions();
        driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
    }

    @Test
    public void testGoogleTitle() {
        driver.get("https://www.google.com");
        assertEquals(driver.getTitle(), "Google");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) driver.quit();
    }
}
