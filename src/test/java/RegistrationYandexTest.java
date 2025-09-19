import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageobject.RegistrationPage;
import pageobject.Generator;
import service.ServiceMethods;

public class RegistrationYandexTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        // заменил на FireFox
        driver = ServiceMethods.getWebDriver("firefox");
    }

    @Test
    @Description("Check registration")
    public void checkRegistrationTrue() throws InterruptedException {
        RegistrationPage objRegisterPage = new RegistrationPage(driver);

        objRegisterPage.open();
        objRegisterPage.enterName(Generator.userName18);
        objRegisterPage.enterEmail(Generator.userEmail18);
        objRegisterPage.enterPassword(Generator.userPassword18);
        Thread.sleep(1000);
        objRegisterPage.clickRegisterButton();
        objRegisterPage.checkStatus();
    }

    @Test
    @Description("Check registration with invalid password")
    public void checkRegistrationWithIncorrectPasswordFalse() throws InterruptedException {
        RegistrationPage objRegisterPage = new RegistrationPage(driver);

        objRegisterPage.open();
        objRegisterPage.enterName(Generator.userName19);
        objRegisterPage.enterEmail(Generator.userEmail19);
        objRegisterPage.enterPassword(Generator.userPasswordFalse);
        Thread.sleep(1000);
        objRegisterPage.clickRegisterButton();
        objRegisterPage.checkAlert();
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}