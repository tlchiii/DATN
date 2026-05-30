package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MyAccountPage extends BasePage{
    public MyAccountPage(WebDriver driver) {
        super(driver);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(myAddress));
    }

    //locator
    By myAddress = By.xpath("//a[@href='#collapseThree']");
    By myInfo = By.xpath("//a[normalize-space()='Thông Tin Cá Nhân']");

    By btnAddNew = By.xpath("//button[@data-bs-toggle='modal']");

    //modal add new address
    By addAddressModal = By.xpath("//div[@id='addAddressModal']");
    By txtAddress = By.xpath("//input[@id='mapSearchInput']");
    By txtName = By.xpath("//input[@id='recipientName']");
    By txtPhone = By.xpath("//input[@id='recipientPhone']");
    By txtSelectedAddress = By.xpath("//textarea[@id='selectedAddress']");
    By txtStreet = By.xpath("//textarea[@id='street']");
    By txtCity = By.xpath("//input[@id='city']");
    //city automation fill

    By selectType = By.xpath("//select[@id='addressType']");
    By checkboxDefault = By.xpath("//input[@id='isDefault']");
    By btnCancel = By.xpath("//button[contains(text(),'Hủy')]");
    By btnSave = By.xpath("//button[contains(text(),'Lưu Địa Chỉ')]");
    By btnCloseModal = By.xpath("//button[@aria-label='Close']");

    //mac dinh check
    By defaultAddr = By.xpath("//span[contains(text(),'Mặc định')]");

    By toastAddSuccess = By.xpath(
            "//span[contains(text(),'Địa chỉ đã được thêm thành công!')]");
    By toastDelSuccess = By.xpath(
            "//span[contains(text(),'Đã xóa địa chỉ thành công!')]");


    By errorNoSelectAddr = By.xpath("//span[text()='Vui lòng chọn từ bản đồ']");

    //div[contains(text(),'Hồ Chí Minh, Việt Nam')]
    private String AddrPattern = "//div[contains(text(),'%s')]";

    // //div[@class='address-item']
    // //div[@id='address-list']//div[@class='address-item']
    // //div[@id='address-list']//div[@class='address-item']//button[contains(text(),'Xóa')]
    // //div[@id='address-list']//div[@class='address-item']//button[contains(text(),'Cập nhật')]

    //address list
    By btnSetDefault = By.xpath("//button[contains(text(),'Đặt làm mặc định')]");

    //update form
    By updateModal = By.xpath("//div[@id='address-form-modal']");
    By txtAddressUpdate = By.xpath("//input[@id='mapSearchInput']");
    By txtNameUpdate = By.xpath("//input[@id='recipientNameUpdate']");
    By txtPhoneUpdate = By.xpath("///input[@id='recipientPhoneUpdate']");
    By cbDefaultUpdate = By.xpath("//input[@id='isDefaultUpdate']");

    By txtSelectedUpdate = By.xpath("//textarea[@id='selectedAddressUpdate']");
    By txtStreetUpdate = By.xpath("///textarea[@id='streetUpdate']");
    By txtCityUpdate = By.xpath("//input[@id='cityUpdate']");

    By btnCancelUpdate = By.xpath("//button[@id='btn-cancel-address-form']");
    By btnSaveUpdate = By.xpath("//button[@id='btn-save-address']");


    public void clickMyAddress()
    {
        this.scroll(myAddress);
        clickByJS(myAddress);
    }
    public void clickAddNew()
    {
        this.scroll(btnAddNew);
        this.clickByJS(btnAddNew);
    }

    public boolean isAddModalDisplay()
    {
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(addAddressModal));
        return modal.isDisplayed();
    }

    public void setSearchAddress(String addr)
    {
        try {
            WebElement txt = driver.findElement(txtAddress);
            txt.clear();
            txt.sendKeys(addr);
            txt.click();
            txt.sendKeys(Keys.ENTER);
            Thread.sleep(500);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void setName(String name)
    {
        driver.findElement(txtName).sendKeys(name);
    }

    public void setPhoneNumber(String phone)
    {
        driver.findElement(txtPhone).sendKeys(phone);
    }

    public String getAddressSelected()
    {
        return driver.findElement(txtSelectedAddress).getText();
    }

    public void setStreet(String addr)
    {
        driver.findElement(txtStreet).clear();
        driver.findElement(txtStreet).sendKeys(addr);
    }

    public void getCity()
    {
        driver.findElement(txtCity).getText();
    }

    public void setTypeAddress(String type)
    {
        Select typeSel = new Select(driver.findElement(selectType));
        typeSel.selectByVisibleText(type);
    }

    public void clickSetDefault()
    {
        wait.until(ExpectedConditions.elementToBeClickable(checkboxDefault));
        this.clickByJS(checkboxDefault);
//        driver.findElement(checkboxDefault).click();
    }

    public void clickCancelAddr()
    {
        this.scroll(btnCancel);
        driver.findElement(btnCancel).click();
    }

    public void clickSaveAddr()
    {
        this.scroll(btnSave);
        driver.findElement(btnSave).click();
    }

    public void clickCloseModal()
    {
        driver.findElement(btnCloseModal).click();
    }

    //type dropdown
    public int getTypeOptionsNumber()
    {
        WebElement dropdown = driver.findElement(selectType);
        Select addrTpeSelect = new Select(dropdown);
        return addrTpeSelect.getOptions().size();
    }

    public String typeAddrDefault()
    {

        WebElement dropdown = driver.findElement(selectType);
        Select addrTpeSelect = new Select(dropdown);
        return addrTpeSelect.getFirstSelectedOption().getText();
    }

    //set defualt checkbox status
    public boolean isSetDefaultCBSelected()
    {
        return driver.findElement(checkboxDefault).isSelected();
    }


    public boolean isAddSuccessMsgDisplayed()
    {

        try {
            WebElement toast =wait.until(ExpectedConditions.visibilityOfElementLocated(toastAddSuccess));
            return toast.isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }

    //check adde is in addr list
    public boolean isAddrInList(String addr)
    {
        String xp = "//div[contains(text(),'" + addr +"')]";
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xp)));
            List<WebElement> addrInList = driver.findElements(By.xpath(xp));
            return !addrInList.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSetDefault(String addr)
    {
        String xp = "//div[contains(text(),'" + addr +"')]" +
                "/ancestor::div[2]//span[contains(text(),'Mặc định')]";
        //div[contains(text(),'Hồ Chí Minh, Việt Nam')]/ancestor::div[2]//span[contains(text(),'Mặc định')]
        try {
            WebElement defLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xp)));
            return defLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAutofill()
    {

        wait.until(driver1 -> {
            String value = driver.findElement(txtStreet).getAttribute("value");
            return value != null && !value.isEmpty();
        });
        String addrSel =  driver.findElement(txtSelectedAddress).getAttribute("value");
        String street =  driver.findElement(txtStreet).getAttribute("value");
        String city =  driver.findElement(txtCity).getAttribute("value");

        return !addrSel.isEmpty() && !street.isEmpty() && !city.isEmpty();
    }

    //validate name & phone
    public String getInputNameMessage()
    {
        WebElement inputPassword = driver.findElement(txtName);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String message = inputPassword.getAttribute("validationMessage");

        return message;
    }

    public String getPhoneEmptyMessage()
    {
        WebElement inputPassword = driver.findElement(txtPhone);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String message = inputPassword.getAttribute("validationMessage");

        return message;
    }

    public String getPhoneFomatMessage()
    {
        WebElement inputPassword = driver.findElement(txtPhone);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String message = inputPassword.getAttribute("title");

        return message;
    }

    public boolean isPhoneInvalid()
    {
        // 1. Kiểm tra trạng thái valid bằng Javascript
        // validity.valid sẽ trả về false nếu dữ liệu không khớp pattern
//        boolean isValid = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
//                .executeScript("return arguments[0].validity.valid;", txtPhone);
        WebElement phone = driver.findElement(txtPhone);
        boolean isValid = (boolean) js.executeScript("return arguments[0].validity.valid;", phone);

        return isValid;
    }

    public boolean isErrorAddrMapDisplayed()
    {
        return driver.findElement(errorNoSelectAddr).isDisplayed();
    }


    public void scroll(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].scrollIntoView(false)",ele);
        wait.until(ExpectedConditions.elementToBeClickable(xpath));
    }

    public void clickByJS(By xpath)
    {
        WebElement ele = driver.findElement(xpath);
        js.executeScript("arguments[0].click()",ele);
    }
}
