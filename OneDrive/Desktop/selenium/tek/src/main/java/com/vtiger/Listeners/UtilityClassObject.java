
package com.vtiger.Listeners;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

public class UtilityClassObject {

    private static ThreadLocal<ExtentTest> test =
            new ThreadLocal<ExtentTest>();

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<WebDriver>();

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }
}


