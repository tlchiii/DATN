package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class LoginDDT extends BaseClass {
    private LoginPage loginpage;

    @BeforeMethod
    public void setupLogin()
    {

        loginpage = new LoginPage(driver);
        driver.get("http://localhost:8081/login");
        driver.manage().window().maximize();
    }

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
    public void loginDataDrivenTest(String email, String pwd)
    {

        try {
            loginpage.setEmail(email);
            loginpage.setPassword(pwd);
            loginpage.clickBtnLogin();

            if(pwd == null || pwd.trim().isEmpty())
            {
                Assert.assertEquals(loginpage.getPasswordErrorMessage()
                        ,"Vui lòng điền vào trường này.");
            }
            if(email == null || email.trim().isEmpty())
            {
                Assert.assertEquals(loginpage.getEmailErrorMessage()
                        ,"Vui lòng điền vào trường này.");
            }
            else if (!email.contains("@"))
            {
                String msg = loginpage.getEmailErrorMessage();
                Assert.assertTrue(msg.contains("Vui lòng bao gồm '@' trong địa chỉ email.")
                        ,"sai định dạng email: " + msg);
            }

            if(!pwd.isEmpty() && !email.isEmpty() && email.contains("@"))
            {
                String message = loginpage.getErrorMessage();
                Assert.assertEquals(message,"Email hoặc mật khẩu không hợp lệ");
            }

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }
}
