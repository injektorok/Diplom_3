package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class LoginPage {
    private WebDriver driver;

    private String loginURL = "https://stellarburgers.nomoreparties.site/login";

    private By emailInput = By.xpath("/html/body/div/div/main/div/form/fieldset[1]/div/div/input");
    private By passwordInput = By.xpath("/html/body/div/div/main/div/form/fieldset[2]/div/div/input");
    private By enterButton = By.xpath("//div/form/button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step
    public LoginPage open() {
        driver.get(loginURL);
        return this;
    }

    @Step
    public void enterEmail(String email) {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.elementToBeClickable(emailInput));
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step
    public void clickEnterButton() {

        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.findElement(enterButton).click();
    }
}