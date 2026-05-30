package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductDetailPage extends BasePage{
    public ProductDetailPage(WebDriver driver) {
        super(driver);

    }

    //locator
    By sizeLoc = By.xpath("//div[@id='size-buttons']//button");

    private By btnBuyNow = By.xpath("//button[@id='buy-now-btn']");
    private By btnAddToCart = By.xpath("//button[@id='add-to-cart-btn']");


    //cart
    private By iconCart = By.xpath("//img[@alt='Cart Icon']");
    private By cartBadge = By.xpath("//span[@class='cart-badge']");
    //số lượng sản phẩm trong cart

    //tym
    // wishlist
    private By iconLike = By.xpath("//i[@id='wishlist-icon']");
    private By wishlistCount = By.xpath("//span[@id='wishlist-count']");

    //số lượng
    // quantity
    private By btnMinus = By.xpath("//button[@id='qty-minus']");
    private By btnPlus = By.xpath("//button[@id='qty-plus']");
    private By quantity = By.xpath("//input[@id='qty-input']");

    //tong tien
    private By tongTien = By.xpath("//span[@id='final-price-display']");

    //thông báo
    private By toast = By.xpath("//div[@class='cart-success-toast show']");
    private By toastMessage =
            By.xpath("//div[contains(text(),'Đã thêm sản phẩm vào giỏ hàng')]");

    private By wishListToast = By.xpath("//span[contains(text(),'Bạn cần đăng nhập để sử dụng chức năng này')]");


    public void chooseSize(String size)  {
        List<WebElement> listSize = driver.findElements(sizeLoc);

        for (WebElement e : listSize) {
            if (e.getText().equals(size)) {
                this.scroll(e);
//                js.executeScript("arguments[0].scrollIntoView(false)",e);
//                wait.until(ExpectedConditions.visibilityOfElementLocated(sizeLoc));
//                js.executeScript("arguments[0].click()",e);
                this.clickByJS(e);
                break;
            }
        }
    }

    public int getCartBadge() {
        List<WebElement> badge = driver.findElements(cartBadge);

        if(badge.size()==0)
        {
            return 0;
        }

        return Integer.parseInt(badge.get(0).getText());
    }

    // like
    public void clickLike() {

        WebElement like = driver.findElement(iconLike);
        this.scroll(iconLike);
        this.clickByJS(like);

    }

    public int getWishListCount()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(wishlistCount));
        String count = driver.findElement(wishlistCount).getText();
        count = count.replaceAll("[^0-9]","");
        return Integer.parseInt(count);
    }

    public void clickMinus() {
        WebElement minus = driver.findElement(btnMinus);

        this.scroll(btnMinus);
        js.executeScript("arguments[0].click()",minus);

    }

    public void clickPlus()  {
        WebElement plus = driver.findElement(btnPlus);

        this.scroll(btnPlus);

        js.executeScript("arguments[0].click()",plus);

    }

    public String getQuantity() {
        return driver.findElement(quantity).getAttribute("value");
    }

    //add to cart btn
    public boolean isAddToCartEnable()  {
        try {
            WebElement button = driver.findElement(btnAddToCart);
            js.executeScript("arguments[0].scrollIntoView({block:'center'})",button);
            wait.until(ExpectedConditions.visibilityOfElementLocated(btnAddToCart));

            button = driver.findElement(btnAddToCart);
            return button.isEnabled();
        } catch (Exception e) {
            return false;
        }

    }

    public void clickAddToCart() {

        WebElement button = driver.findElement(btnAddToCart);

        this.scroll(btnAddToCart);
        js.executeScript("arguments[0].click()",button);
    }

    public boolean isBuyNowEnable() {
        try{
            WebElement e = driver.findElement(btnBuyNow);
            js.executeScript("arguments[0].scrollIntoView({block:'center'})",e);
            wait.until(ExpectedConditions.visibilityOfElementLocated(btnBuyNow));

            return driver.findElement(btnBuyNow).isEnabled();
        } catch (Exception e) {
            return false;
        }

    }

    public void clickBuyNow()  {

        WebElement button = driver.findElement(btnBuyNow);
        this.scroll(btnBuyNow);

        js.executeScript("arguments[0].click()",button);

    }

    // total price
    public String getTongTien() {
        String tt = driver.findElement(tongTien).getText(); //20.000 đ
        tt = tt.replaceAll("[^0-9]","");
        return tt;
    }

    //alert cảnh báo tồn kho
    public String getAlertMesage()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public void alertConfirm()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    //toast khi thêm vào giỏ hàng thành công
    public boolean isToastAppear() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(toast));
        return driver.findElement(toast).isDisplayed();
    }

    public String getToastMessage() {
        return driver.findElement(toastMessage).getText();
    }

    //toast like
    public boolean isWishListToastDisplayed()
    {
        try {

            return wait.until(ExpectedConditions.visibilityOfElementLocated(wishListToast)).isDisplayed();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    //click cart
    public void clickCartIcon()
    {

        WebElement cart = driver.findElement(iconCart);
        wait.until(ExpectedConditions.visibilityOfElementLocated(iconCart));
        js.executeScript("arguments[0].click()",cart);
    }

}
