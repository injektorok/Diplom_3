package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecoveryPasswordPage {
    private WebDriver driver;

    private String recoverPasswordURL = "https://stellarburgers.nomoreparties.site/forgot-password";
    private By enterButton = By.xpath(".//a[text()='Войти']");

    public RecoveryPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step
    public RecoveryPasswordPage open() {
        driver.get(recoverPasswordURL);
        return this;
    }

    @Step
    public void clickEnterButtonRecoveryPage() {
        driver.findElement(enterButton).click();
    }
}