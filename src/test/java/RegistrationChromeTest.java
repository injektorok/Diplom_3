import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageobject.RegistrationPage;
import pageobject.Generator;
import service.ServiceMethods;

public class RegistrationChromeTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = ServiceMethods.getWebDriver("chrome");
    }

    @Test
    @Description("Check registration")
    public void checkRegistrationTrue() {
        RegistrationPage objRegisterPage = new RegistrationPage(driver);

        objRegisterPage.open();
        objRegisterPage.enterName(Generator.userName16);
        objRegisterPage.enterEmail(Generator.userEmail16);
        objRegisterPage.enterPassword(Generator.userPassword16);
        objRegisterPage.clickRegisterButton();
        objRegisterPage.checkStatus();
    }

    @Test
    @Description("Check registration with invalid password")
    public void checkRegistrationWithIncorrectPasswordFalse() {
        RegistrationPage objRegisterPage = new RegistrationPage(driver);

        objRegisterPage.open();
        objRegisterPage.enterName(Generator.userName17);
        objRegisterPage.enterEmail(Generator.userEmail17);
        objRegisterPage.enterPassword(Generator.userPasswordFalse);
        objRegisterPage.clickRegisterButton();
        objRegisterPage.checkAlert();
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}