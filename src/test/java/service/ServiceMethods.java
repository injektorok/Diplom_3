package service;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ServiceMethods {

    // фабрика драйверов браузеров
    public static WebDriver getWebDriver(String browserName){
        switch (browserName){
            case "chrome":
                return new ChromeDriver();
            case "firefox":
                return new FirefoxDriver();
            /*case "yandex":
                return new YandexDriver();*/
            default:
                throw new RuntimeException("Incorrect BrowserName");
        }
    }
}
