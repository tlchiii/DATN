package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        super(driver);
    }

    //locator
    By menu = By.xpath("//i[@class='fa fa-bars']");
    By menuMyAccount = By.xpath("//a[contains(text(),'Tài Khoản')]");
    By menuLogin = By.xpath("//a[contains(text(),'Đăng nhập')]");
    By menuRegister = By.xpath("//a[contains(text(),'Đăng ký')]");
    By menuMyOrder = By.xpath("//a[contains(text(),'Đơn hàng')]");

    By menuCart = By.xpath("//a[contains(text(),'giỏ hàng')]");

    By menuLikedProduct = By.xpath("//a[contains(text(),'Sản phẩm yêu thích')]");
    By iconCart = By.xpath("//i[@class='fa fa-bars']");

    //search
    By txtSearch = By.xpath("//input[@placeholder='Tìm kiếm sản phẩm']");
    By btnSearch = By.xpath("//button[contains(text(),'Tìm kiếm')]");
    By searchResults = By.xpath("//div[@id='productList']//div[@class='product-name']");
    By noProduct = By.xpath("//h4[contains(text(),'Không có sản phẩm nào')]");
    //method action

    public void clickMyAccount()
    {
        driver.findElement(menuMyAccount).click();
    }

    public void clickLogin()
    {
        driver.findElement(menuLogin).click();
    }

    public void clickRegister()
    {
        driver.findElement(menuRegister).click();
    }

    public void clickCartIcon()
    {
        driver.findElement(iconCart).click();
    }

    public void setProductSearch(String product)
    {

        WebElement search = driver.findElement(txtSearch);
        search.sendKeys(product);
    }

    public void clickSeach()  {
        this.scroll(btnSearch);
        this.clickByJS(btnSearch);
    }

    public int countNumberResult()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Đợi cho đến khi phần tử xuất hiện và có thể tương tác được
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
        List<WebElement> listPro = driver.findElements(searchResults);

        return listPro.size();
    }
    public String getFirstProductName()
    {

        // Đợi cho đến khi phần tử xuất hiện và có thể tương tác được
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResults));
        List<WebElement> listPro = driver.findElements(searchResults);

        return listPro.get(0).getText();
    }

    public boolean isNoProductNoticeDisplayed()
    {
        return driver.findElement(noProduct).isDisplayed();
    }

    public String getEmptyMessage()
    {
        WebElement inputPassword = driver.findElement(txtSearch);
        String message = inputPassword.getAttribute("validationMessage");

        return message;
    }

    public String getBlankSpaceMessage()
    {
        WebElement inputPassword = driver.findElement(txtSearch);
        String message = inputPassword.getAttribute("title");

        return message;
    }
}

