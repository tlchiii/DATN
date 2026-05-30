package testCases;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.LoginPage;
import pageObjects.ShopPage;
import testBase.BaseClass;
import utilities.DataProviders;

import java.time.Duration;
import java.util.Set;

public class LoginTest extends BaseClass{

    private LoginPage loginpage;

    @BeforeMethod
    public void setupLogin()
    {

        loginpage = new LoginPage(driver);
        driver.get("http://localhost:8081/login");
        driver.manage().window().maximize();
    }

    @Test(priority = 0,description = "Dang nhap thanh cong")
    public void TC_LOGIN_001()
    {
        try {
            loginpage.setEmail("hoangem2357@gmail.com");
            loginpage.setPassword("123456");
            loginpage.clickBtnLogin();

            Thread.sleep(500);
            String url = driver.getCurrentUrl();
            Assert.assertTrue(url.contains("/shop"));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @Test(priority = 0,description = "Dang nhap thanh cong mật khẩu dài hơn 6 ký tự")
    public void TC_LOGIN_002()
    {
        try{
            loginpage.setEmail("avan61141@gmail.com");
            loginpage.setPassword("test@123");
            loginpage.clickBtnLogin();

            Thread.sleep(500);
            String url = driver.getCurrentUrl();
            Assert.assertTrue(url.contains("/shop"));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @Test(priority = 3)
    public void TC_LOGIN_008()
    {
        loginpage.setEmail("chilinky521@gmail.com");
        loginpage.setPassword("12345");
        loginpage.clickBtnLogin();

        String msg = loginpage.getPasswordErrorMessage();
        Assert.assertTrue(msg
                        .contains("Hãy kéo dài văn bản này thành 6 ký tự trở lên")
                ,msg+"");
    }

    @Test(priority = 4)
    public void TC_LOGIN_009()
    {
        try {
            loginpage.setEmail("chilinky521@gmail.com");
            loginpage.setPassword("123456");
            loginpage.clickRemember();
            loginpage.clickBtnLogin();
            ShopPage sp = new ShopPage(driver);

            Set<Cookie> cookies = driver.manage().getCookies();
            driver.quit();
            driver = new ChromeDriver();
            driver.get("http://localhost:8081/user/shop");
            for (Cookie cookie : cookies) {
                driver.manage().addCookie(cookie);
            }
            driver.navigate().refresh();

            Thread.sleep(500);
            Assert.assertTrue(driver.getCurrentUrl().contains("/shop"));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @Test(priority = 5)
    public void TC_LOGIN_010()  {
        loginpage.setEmail("chilinky521@gmail.com");
        loginpage.setPassword("123456");
        loginpage.clickBtnLogin();
        ShopPage sp = new ShopPage(driver);

        driver.quit();
        driver = new ChromeDriver();
        driver.get("http://localhost:8081/user/shop");

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test(priority = 6)
    public void TC_LOGIN_011() throws InterruptedException {
        loginpage.clickResetPassword();

        Assert.assertTrue(driver.getTitle().contains("Reset Password || DeeG Shop"));
    }

    @Test(priority = 7)
    public void TC_LOGIN_012() {
        loginpage.loginByKeyBoard("chilinky521@gmail.com","123456");
        ShopPage sp = new ShopPage(driver);

        Assert.assertTrue(driver.getCurrentUrl().contains("/shop"));
    }

    @Test(priority = 8)
    public void TC_LOGIN_013() {
        loginpage.clickRegisterNow();
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"));
    }
}
