package pageObjects;

import com.beust.ah.A;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MyOrderPage extends BasePage{
    public MyOrderPage(WebDriver driver) {
        super(driver);
    }

    //locator
    By instockCount = By.xpath("//span[@id='count-IN_STOCK']");
    By orderCancelTab = By.xpath("//a[@data-status='CANCEL']");
    By calcelCount = By.xpath("//span[@id='count-CANCEL']");


    //number order
    By orderlist = By.xpath("//div[@id='orders-list']/div");
    By btnCancelOrders = By.xpath("//button[@class='btn-cancel-order']");
    By btnDetails = By.xpath("//a[contains(text(),'Xem chi tiết')]");

    public void waiting()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(instockCount));
    }
    public void clickTabCancel()
    {
        driver.findElement(orderCancelTab).click();
    }

    public boolean isCancelBtnClickable()
    {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(btnCancelOrders));
            List<WebElement> listBtn = driver.findElements(btnCancelOrders);

            for(WebElement btn : listBtn)
            {
                if(!btn.isEnabled())
                {
                    return false;
                }

            }

            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void clickCancelBtn()
    {
        List<WebElement> listBtn = driver.findElements(btnCancelOrders);

        this.scroll(listBtn.get(0));
        listBtn = driver.findElements(btnCancelOrders);
        this.clickByJS(listBtn.get(0));
    }


    public String getOrderID()
    {
        List<WebElement> list = driver.findElements(orderlist);
        if(list.isEmpty())
        {
            return null;
        }
        return list.get(0).getAttribute("data-order-id");

    }

    public boolean isOrderDeleted(String id)
    {
        By xp = By.xpath("//div[@data-order-id='" + id + "']");
        try{
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(xp));
        } catch (Exception e) {
            return false;
        }

    }

    //alert thong bao huy thanh cong
    public String getAlertMsg()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public void acceptAlret()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public void cancelAlret()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }

    public int getBadgeWaitConfirm()
    {
        try {
            this.scroll(instockCount);
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(instockCount));
            return Integer.parseInt(badge.getText().trim());

        } catch (Exception e)
        {
            System.out.println("Badge 'Canceled' không tìm thấy hoặc không hiển thị");
            return 0;
        }
    }

    public int getBadgeCanceled()
    {
        try {
            this.scroll(calcelCount);
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(calcelCount));
            return Integer.parseInt(badge.getText().trim());
        } catch (Exception e) {
            System.out.println("Badge 'Canceled' không tìm thấy hoặc không hiển thị");
            return 0;
        }
    }

    public void clickDetailBtn()
    {
        try{
            List<WebElement> listBtn = driver.findElements(btnDetails);
            this.scroll(listBtn.getFirst());
            this.clickByJS(listBtn.getFirst());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
