package org.example.driver;


import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumAndroidDriver {

    private static AndroidDriver<MobileElement> driver;
    private static String emulador = "emulator-5554";
    private static String platformName = "Android";
    private static String platformVersion = "16";

    public static AndroidDriver<MobileElement> getDriver(){
        if (driver == null ) {
            System.out.println("Inicializando Appium Driver...");
            inicializarDriver();
        } else {
            System.out.println("Driver ya iniciado - Session: " + driver.getSessionId());
        }
        return driver;
    }

    private static void inicializarDriver() {
        try {
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("deviceName", emulador);
            capabilities.setCapability("platformName", platformName);
            capabilities.setCapability("platformVersion", platformVersion);
            capabilities.setCapability("appPackage", "com.sourcey.materialloginexample");
            capabilities.setCapability("appActivity", "com.sourcey.materiallogindemo.LoginActivity");
            capabilities.setCapability("autoGrantPermissions", true);

            driver = new AndroidDriver<>(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Error al inicializar el driver de Appium", e);
        }
    }

    public static void cerrarDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
