package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CheckOutPage extends BasePage{
    public CheckOutPage(WebDriver driver) {
        super(driver);
    }

    //locator
    By addrDefault = By.xpath("//div[@class='address-detail']");
    By changeAddressBtn = By.xpath("//button[@id='btn-change-address']");
    By changeAddrModal = By.xpath("//div[@id='address-modal']");

    By addressCheckbox = By.xpath("//div[@id='address-modal-list']" +
            "/div[contains(@class,'address-radio-item')]//input");
    By confirmChange = By.xpath("//button[@id='btn-modal-confirm']");
    By cancelChange = By.xpath("//button[@id='btn-modal-cancel']");
    By addNewAddress = By.xpath("//div[@id='btn-add-address']");

    //nút thêm ngay khi user chưa có địa chỉ
    By noticeNoAddr = By.xpath("//i[@class='fa fa-exclamation-triangle']");
    By addAdressNow = By.xpath("//a[@id='btn-open-add-address']");
    By addAddressModal = By.xpath("//body/div[@id='address-form-modal']/div[1]");

    //modal thêm địa chỉ mới khi đã có điaj chỉ
    By addrFormModal = By.xpath("//div[@id='address-form-modal']");

    //modal element
    By txtMapSearch = By.xpath("//input[@id='paymentMapSearchInput']");
    By txtName = By.xpath("//input[@id='paymentRecipientName']");
    By txtPhone = By.xpath("//input[@id='paymentRecipientPhone']");
    By btnSave = By.xpath("//button[contains(text(),'Lưu Địa Chỉ')]");
    By btnCancel = By.xpath("//button[@id='cancelAddressFooterBtn']");

    // product subtotal
    By productSubtotal = By.xpath("//div[@class='product-table-row']//div[@class='product-total']");

    By orderVoucherList = By.xpath("//div[@id='order-voucher-list']//input[@name='order-voucher']");
    By shipVoucherList =
            By.xpath("//div[@id='shipping-voucher-list']//input[@name='shipping-voucher']");

    By confirmOrderVoucher = By.xpath("//button[@id='btn-confirm-order-voucher']");
    By confirmShipVoucher = By.xpath("//button[@id='btn-confirm-shipping-voucher']");

    By codCheckbox = By.xpath("//input[@id='payment-cod']");
    By payOSCheckbox = By.xpath("//input[@id='payment-payos']");

    By subtotal = By.xpath("//span[@id='subtotal-price']");
    By shippingFee = By.xpath("//span[@id='shipping-fee']");
    By totalPrice = By.xpath("//span[@id='final-total-price']");
    By newShipFee = By.xpath("//span[@id='shipping-fee']//span[last()]");

    By btnPlaceOrder = By.xpath("//button[@id='btn-payment']");

    //cart badge
    By cartBadge = By.xpath("//span[@class='cart-badge']");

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

    //them ngay địa chỉ
    public void clickAddNowAddress()
    {

        driver.findElement(addAdressNow).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addAddressModal));
    }

    public boolean isAddNowAddressModalDisplayed()
    {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(addAddressModal))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }

    //them địa chỉ mới trong popup
    public void clickAddNewAddress()
    {
        driver.findElement(addNewAddress).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addrFormModal));
    }

    public boolean isAddrFormModalDisplayed()
    {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(addrFormModal))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    //voucher
    public void chooseOrderVoucher(int index)
    {
        this.scroll(orderVoucherList);
        WebElement voucher = driver.findElements(orderVoucherList).get(index);
        this.clickByJS(voucher);
    }

    public void applyOrderVoucher()
    {
        this.scroll(confirmOrderVoucher);
        this.clickByJS(confirmOrderVoucher);
    }

    public void chooseShipVoucher(int index)
    {
        this.scroll(shipVoucherList);
        List<WebElement> voucherList = driver.findElements(shipVoucherList);
        this.clickByJS(voucherList.get(index));
    }

    public void applyShipVoucher()
    {
        this.scroll(confirmShipVoucher);
        this.clickByJS(confirmShipVoucher);
    }

    public boolean isOrderVoucherSelected(int index)
    {

        List<WebElement> vouchers = driver.findElements(orderVoucherList);
        return vouchers.get(index).isSelected();
    }

    public boolean isShipVoucherSelected(int index)
    {

        List<WebElement> vouchers = driver.findElements(shipVoucherList);
        return vouchers.get(index).isSelected();
    }

    public void clickCodPayment()
    {
        this.scroll(codCheckbox);
        this.clickByJS(codCheckbox);
    }

    public boolean isCodChecked()
    {
        return driver.findElement(codCheckbox).isSelected();
    }

    public void clickPayOS()
    {
        this.scroll(payOSCheckbox);
        this.clickByJS(payOSCheckbox);

    }

    public boolean isPayOSChecked()
    {
        return driver.findElement(payOSCheckbox).isSelected();
    }

    //btn mua dat hang
    public void clickBtnOrder()
    {
        this.scroll(btnPlaceOrder);
        this.clickByJS(btnPlaceOrder);

    }

    public boolean isOrderBtnEndable()
    {

        return driver.findElement(btnPlaceOrder).isEnabled();
    }

    public String getShippingFee()
    {
        String fee = driver.findElement(shippingFee).getText();
        fee = fee.replaceAll("[^0-9]","");
        return fee;
    }

    public String getNewShippingFee()
    {
        try {
            String fee = driver.findElement(newShipFee).getText();
            fee = fee.replaceAll("[^0-9]","");
            return fee;
        } catch (Exception e) {
            return "0";
        }

    }

    public String getTotalPrice()
    {
        String total = driver.findElement(subtotal).getText();
        total = total.replaceAll("[^0-9]","");
        return total;
    }
    public String getTotalPay()
    {
        String total = driver.findElement(totalPrice).getText();
        total = total.replaceAll("[^0-9]","");
        return total;
    }

    public void acceptAlert()
    {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public String getAlertMessage()
    {
        try{
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            return alert.getText();
        } catch (Exception e) {
            return "";
        }

    }

    //dịa chỉ
    public String getOrderAddr()
    {
        return driver.findElement(addrDefault).getText();
    }

    public void clickChangeAddr()
    {
        this.scroll(changeAddressBtn);
        this.clickByJS(changeAddressBtn);
//        driver.findElement(changeAddressBtn).click();
    }

    public void chooseNewAddr()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(changeAddrModal));
        List<WebElement> listAddress = driver.findElements(addressCheckbox);

        listAddress.get(1).click();
    }

    public void clickConfirmChange()
    {
        driver.findElement(confirmChange).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(changeAddrModal));
    }

    public void clickCancelChange()
    {
        driver.findElement(cancelChange).click();
    }

    public boolean isNoticeNoAddressDisplayed()
    {
        return driver.findElement(noticeNoAddr).isDisplayed();
    }

    //tính tổng tiền các sản phẩm
    public double getSumProductPrice()
    {
        List<WebElement> listSubtotal = driver.findElements(productSubtotal);
        double sum = 0;
        for(WebElement e : listSubtotal)
        {
            String subtotal = e.getText();
            subtotal = subtotal.replaceAll("[^0-9]","");
            sum += Double.parseDouble(subtotal);
        }

        return sum;
    }


    public void setSearchAddress(String addr)
    {
        WebElement txt = driver.findElement(txtMapSearch);
        txt.clear();
        txt.sendKeys(addr);
        txt.click();
        txt.sendKeys(Keys.ENTER);
    }

    public void setName(String name)
    {
        driver.findElement(txtName).sendKeys(name);
    }

    public void setPhoneNumber(String phone)
    {
        driver.findElement(txtPhone).sendKeys(phone);
    }

    public void clickCancelAddr()
    {
        this.scroll(btnCancel);
        driver.findElement(btnCancel).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(addAddressModal));
    }

    public void clickSaveAddr()
    {
        this.scroll(btnSave);
        driver.findElement(btnSave).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(addAddressModal));
    }

}
