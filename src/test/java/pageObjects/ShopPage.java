package pageObjects;

import com.beust.ah.A;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ShopPage extends BasePage{

    public ShopPage(WebDriver driver) {
        super(driver);
    }

    // //div[@id='productList']//div[@class='single-product ']

    By menuIcon = By.xpath("//i[@class='fa fa-bars']");
    By menuMyAccount = By.xpath("//a[contains(text(),'Tài khoản')]");
    By menuLogin = By.xpath("//a[contains(text(),'Đăng nhập')]");
    By menuRegister = By.xpath("//a[contains(text(),'Đăng ký')]");
    By menuMyOrder = By.xpath("//a[contains(text(),'Đơn hàng')]");

    //icon cart
    By iconCart = By.xpath("//div[@class='cart-menu']//li[2]//a[1]");

    By searchInput = By.xpath("//input[@id='searchInput']");
    By searchBtn = By.xpath("//button[@id='searchBtn']");

    //result search
    By results = By.xpath("//div[@id='productList']//div[@class='product-img']/a");
    // //div[@id='productList']//div[@class='product-name']

    public void loading()
    {
        //chờ element xuất hiện trong dom
        wait.until(ExpectedConditions.presenceOfElementLocated(menuIcon));
    }
    public void setProductName(String product)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement search = driver.findElement(searchInput);
        js.executeScript("arguments[0].scrollIntoView()",search);
        search.sendKeys(product);
    }

    public void clickSearch()  {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement search = driver.findElement(searchBtn);
        js.executeScript("arguments[0].scrollIntoView()",search);
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBtn));

        js.executeScript("arguments[0].click()",search);
    }

    public void clickProduct()
    {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(results));
            List<WebElement> proList = driver.findElements(results);
            proList.get(0);
            this.scroll(proList.get(0));

            proList = driver.findElements(results);
            WebElement n = proList.get(0);
            this.clickByJS(n);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void acceptAlert()
    {
        Alert passwordAlert = wait.until(ExpectedConditions.alertIsPresent());
        passwordAlert.accept();
    }


    public void clickCartIcon()
    {
        try {
            WebElement cart = driver.findElement(iconCart);
            wait.until(ExpectedConditions.visibilityOfElementLocated(iconCart));
            js.executeScript("arguments[0].click()",cart);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    //menu
    public void clickMyAccount()
    {
        try{
            Actions act = new Actions(driver);
            WebElement menu = driver.findElement(menuIcon);
            act.moveToElement(menu).perform();
            Thread.sleep(1000);
            WebElement acct =  wait.until(ExpectedConditions.elementToBeClickable(menuMyAccount));
            act.moveToElement(acct).click(acct).perform();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void clickMyOrder()
    {
        try {
            Actions act = new Actions(driver);
            WebElement menu = driver.findElement(menuIcon);
            act.moveToElement(menu).perform();

            Thread.sleep(1000);
            WebElement acct =  wait.until(ExpectedConditions.elementToBeClickable(menuMyOrder));
            act.moveToElement(acct).click(acct).perform();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void scroll(By xpath)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].scrollIntoView()",ele);
        wait.until(ExpectedConditions.visibilityOfElementLocated(xpath));
    }

    public void clickByJS(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].click()",ele);
    }
}
