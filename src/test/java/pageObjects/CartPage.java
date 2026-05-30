package pageObjects;

import lombok.experimental.FieldDefaults;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage{

    public CartPage(WebDriver driver) {
        super(driver);
    }

    //locator
    By tablerows = By.xpath("//tbody//tr[@data-detail-id]");

    By selectAll = By.xpath("//input[@id='select-all-items']");
    By totalPrice = By.xpath("//span[@id='totalPrice']");

    By btnBuy = By.xpath("//button[@id='btn-continue-payment']");
    By linkShop = By.xpath("//div[@class='col-md-12']//div//div//a[@href='/user/shop']");

    // message empty cart
    By emptyCartMSG = By.xpath("//td[@class='text-center']");

    //cart badge
    By cartBadge = By.xpath("//span[@class='cart-badge']");

    //toast delete success
    By toastDel = By.xpath("//div[@class='cart-success-toast show']");
    By toastMessage = By.xpath("//div[@class='cart-success-toast show']//span");

    //toast out of stock
    By toastOutOfStock = By.xpath("//span[contains(text(),'❌ Số lượng vượt quá tồn kho. Chỉ còn 3 sản phẩm')]");

    //toast click buy when cart empty
    By toastEmptyCart = By.xpath("//div[@class='cart-error-toast show']");

    // Khai báo Locator dạng chuỗi (không phải đối tượng By) để dùng String.format
    private String checkboxPattern = "//tbody//tr[%d]//td[1]//input[@type='checkbox']";

    // xpath nut tăng giảm từng sp
    /*
    //div[@class='table-responsive']//tbody//tr[1]//td[6]//button[contains(@class,'decrease')]
     //div[@class='table-responsive']//tbody//tr[1]//td[6]//button[contains(@class,'increase')]
   */
    // thành tiền từng sản phẩm
    // //div[@class='table-responsive']//tbody//tr[1]//td[7]//span

    private String minusPattern = "//tbody//tr[%d]//td[6]//button[contains(@class,'decrease')]";
    private String plusPattern  = "//tbody//tr[%d]//td[6]//button[contains(@class,'increase')]";
    private String subtotalPattern = "//tbody//tr[%d]//td[7]//span";
    private String deletePattern = "//tbody//tr[%d]//td[8]//button";

    private String productNamePattern = "//tbody//tr[%d]//td[3]//a";
    private String proNumberPattern = "//tbody//tr[%d]//td[6]//input";
    // //tbody//tr[1]//td[6]//input

    public boolean isSelectAll()
    {
        return driver.findElement(selectAll).isSelected();
    }

    public void clickSelectAll()
    {
        driver.findElement(selectAll).click();
    }

    public int getNumberProduct()
    {

        return driver.findElements(tablerows).size();
    }

    public String getProductName(int index)
    {
         String xpath = String.format(productNamePattern,index);
         return driver.findElement(By.xpath(xpath)).getText();
    }

    public void clickCheckBoxSelectItem(int index)
    {
        String xpath = String.format(checkboxPattern,index);
        WebElement checkbox =  driver.findElement(By.xpath(xpath));

        checkbox.click();
    }


    public void clickMinusProduct(int index)
    {
        List<WebElement> productRows = driver.findElements(tablerows);
        String xpath = String.format(minusPattern,index);

        driver.findElement(By.xpath(xpath)).click();
    }

    public void clickPlusProduct(int index)
    {
        String xpath = String.format(plusPattern,index);

        this.scroll(By.xpath(xpath));
        driver.findElement(By.xpath(xpath)).click();
    }

    public String getSubtotal(int index)
    {
        String xpath = String.format(subtotalPattern,index);

        String subtotal = driver.findElement(By.xpath(xpath)).getText();
        subtotal = subtotal.replaceAll("[^0-9]","");
        return subtotal;
    }

    public Double calToTalPrice()
    {
        int products = driver.findElements(tablerows).size();
        Double total = 0.0;
        for(int i=0; i< products; i++)
        {
            total += Double.parseDouble(this.getSubtotal(i+1));
        }

        return total;
    }

    public void clickDeleteProduct(int index)
    {
        List<WebElement> productRows = driver.findElements(tablerows);
        String xpath = String.format(deletePattern,index);

        this.clickByJS(By.xpath(xpath));

    }

    public void clearCart()
    {
        List<WebElement> productRows = driver.findElements(tablerows);
        while (!productRows.isEmpty()) {
            String firstRowDeleteBtn = String.format(deletePattern, 1);

            try {
                WebElement btn = driver.findElement(By.xpath(firstRowDeleteBtn));
                this.clickByJS(btn); // Dùng JS click cho ổn định

                // Xử lý Alert nếu có
                wait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();

                // 2. Cực kỳ quan trọng: Chờ cho dòng đó biến mất hoặc trang load lại
                // 3. Cập nhật lại danh sách productRows để kiểm tra điều kiện vòng lặp
                productRows = driver.findElements(tablerows);

            } catch (Exception e) {
                System.out.println("Dọn dẹp xong hoặc lỗi: ");
                break;
            }
        }

    }

    public int getProQuantity(int index)
    {
        String xpath = String.format(proNumberPattern,index);
        wait.until(ExpectedConditions.visibilityOfElementLocated(tablerows));
        String n = driver.findElement(By.xpath(xpath)).getAttribute("value");
        return Integer.parseInt(n);
    }

    //alert confirm delete product from cart
    public void acceptDeleteAlert()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public void dismissDeleteAlert()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }


    public Double getTotal()
    {
        this.scroll(totalPrice);
        String total = driver.findElement(totalPrice).getText();
        total = total.replaceAll("[^0-9]","");
        return Double.parseDouble(total);
    }

    public void clickBuy()
    {
        this.scroll(btnBuy);
//        driver.findElement(btnBuy).click();
        this.clickByJS(btnBuy);
//        wait.until(ExpectedConditions.urlContains("payment"));
    }

    public String getPageTitle()
    {

        return driver.getTitle();
    }

    public void scroll(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].scrollIntoView(false)",ele);
        wait.until(ExpectedConditions.visibilityOfElementLocated(xpath));
    }

    public void clickByJS(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].click()",ele);
    }

    //out of stock message
    public boolean isOutOfStockMessageDisplayed()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastOutOfStock));
        return driver.findElement(toastOutOfStock).isDisplayed();
    }

    //toast delete success
    public boolean isToastDeleteDisplayed()
    {
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(toastDel));
            WebElement delToast = driver.findElement(toastDel);
            return delToast.isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }

    public String getToastMessage()
    {
        return driver.findElement(toastMessage).getText();
    }

    //empty cart
    public String getEmptyCartMessage()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMSG));
        return driver.findElement(emptyCartMSG).getText();
    }

    //toast khi nhấn mua mà giỏ hàng trống
    public boolean isEmptyToastDisplayed()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastEmptyCart));
        return driver.findElement(toastEmptyCart).isDisplayed();
    }

    //cart badge
    public int getCartBadge() {
        try{
            List<WebElement> badge = driver.findElements(cartBadge);

            if(badge.size()==0)
            {
                return 0;
            }
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
             badge = driver.findElements(cartBadge);
            return Integer.parseInt(badge.get(0).getText());
        } catch (Exception e) {
            return 0;
        }

    }

}
