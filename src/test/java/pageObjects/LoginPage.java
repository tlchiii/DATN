package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //locator
    By txtEmail = By.xpath("//input[@placeholder='Email']");
    By txtPassword = By.xpath("//input[@placeholder='Mật khẩu']");
    By checkboxRemember = By.xpath("//input[@id='remember']");

    By erroMessage = By.xpath("//p[contains(text(),'Email hoặc mật khẩu không hợp lệ')]");

    By btnLogin = By.xpath("//button[contains(text(),'Đăng Nhập')]");
    By linkRegisterNow = By.xpath("//a[contains(text(),'Đăng ký ngay')]");
    By linkresetPassword = By.xpath("//a[contains(text(),'Quên mật khẩu?')]");

    public void setEmail(String email)
    {
        driver.findElement(txtEmail).sendKeys(email);
    }

    public void setPassword(String pwd)
    {
        driver.findElement(txtPassword).sendKeys(pwd);
    }

    public void clickRemember()
    {
        driver.findElement(checkboxRemember).click();
    }

    public void clickBtnLogin()
    {

        this.scroll(btnLogin);
        WebElement login = driver.findElement(btnLogin);
        login.click();
    }

    public boolean isErrorMessageDisplayed()
    {
        return driver.findElement(erroMessage).isDisplayed();
    }

    public String getErrorMessage()
    {
        return driver.findElement(erroMessage).getText();
    }
    public String getEmailErrorMessage()
    {
        WebElement inputEmail = driver.findElement(txtEmail);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String message = (String) js.executeScript("return arguments[0].validationMessage;",inputEmail);

        return message;
    }

    public String getPasswordErrorMessage()
    {
        WebElement inputPassword = driver.findElement(txtPassword);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String message = (String) js.executeScript("return arguments[0].validationMessage;",inputPassword);

        return message;
    }

    public void clickResetPassword()
    {
        driver.findElement(linkresetPassword).click();
    }

    public void loginByKeyBoard(String email, String pwd)
    {
        Actions act = new Actions(driver);

        driver.findElement(txtEmail).sendKeys(email);
        act.sendKeys(Keys.TAB).sendKeys(pwd).
                sendKeys(Keys.TAB).sendKeys(Keys.TAB)
                .sendKeys(Keys.TAB).sendKeys(Keys.ENTER).perform();
    }

    public void clickRegisterNow()
    {
        this.clickByJS(linkRegisterNow);

    }

}
