package apptest;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class SimpleDemoAPKTest {
    static AppiumDriver driver;

    public static void main(String[] args) throws MalformedURLException {
        runApp();
    }

    public static void runApp() throws MalformedURLException {
        DesiredCapabilities cap = new DesiredCapabilities();

        cap.setCapability("appium:autoGrantPermissions", true);
        cap.setCapability("appium:deviceName", "sdk_gphone64_x86_64");
        cap.setCapability("appium:udid", "emulator-5554");
        cap.setCapability("platformName", "Android");
        cap.setCapability("appium:platformVersion", "16");
        cap.setCapability("appium:automationName", "UiAutomator2");
        cap.setCapability("appium:appPackage", "org.simple.clinic.staging");
        cap.setCapability("appium:appActivity", "org.simple.clinic.setup.SetupActivity");

        URL url = new URL("http://127.0.0.1:4723");

        driver = new AppiumDriver(url, cap);

        driver.findElement(AppiumBy.id("org.simple.clinic.staging:id/nextButton")).click();
        driver.findElement(AppiumBy.id("org.simple.clinic.staging:id/getStartedButton")).click();
    }
}