import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageobject.MainPage;
import service.ServiceMethods;

import static org.junit.Assert.assertTrue;

public class TabYandexTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        // заменил на FireFox
        driver = ServiceMethods.getWebDriver("firefox");
    }

    @Test
    @Description("Check click on the sauce tab")
    public void checkSauceTrue() {
        MainPage objMainPage = new MainPage(driver);

        objMainPage.open();
        objMainPage.clickTabSauce();
        assertTrue(objMainPage.getSauceTabClassValue().contains("current"));
    }

    @Test
    @Description("Check click on the bun tab")
    public void checkBunTrue() {
        MainPage objMainPage = new MainPage(driver);

        objMainPage.open();
        objMainPage.clickTabSauce();
        objMainPage.clickTabBun();
        assertTrue(objMainPage.getBunTabClassValue().contains("current"));
    }

    @Test
    @Description("Check click on the filler tab")
    public void checkFillerTrue() {
        MainPage objMainPage = new MainPage(driver);

        objMainPage.open();
        objMainPage.clickTabFiller();
        assertTrue(objMainPage.getFillerTabClassValue().contains("current"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}