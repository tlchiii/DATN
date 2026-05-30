package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public BasePage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    public void scroll(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].scrollIntoView({block:'center'})",ele);
        wait.until(ExpectedConditions.visibilityOfElementLocated(xpath));
    }

    public void scroll(WebElement e)
    {

        js.executeScript("arguments[0].scrollIntoView({block:'center'})",e);
        wait.until(ExpectedConditions.elementToBeClickable(e));
    }

    public void clickByJS(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].click()",ele);
    }

    public void clickByJS(WebElement e)
    {
        js.executeScript("arguments[0].click()",e);
    }
}
