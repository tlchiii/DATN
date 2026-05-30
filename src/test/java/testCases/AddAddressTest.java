package testCases;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.ShopPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class AddAddressTest extends BaseClass {

    private LoginPage loginpage;
    private ShopPage shoppage;
    private MyAccountPage myaccpage;

    @BeforeMethod
    public void setupAdddress()
    {
        driver.get(baseurl +"/login");
        loginpage = new LoginPage(driver);

        loginpage.setEmail("avan61141@gmail.com");
        loginpage.setPassword("test@123");
        loginpage.clickBtnLogin();

        shoppage = new ShopPage(driver);
        shoppage.loading();
        shoppage.clickMyAccount();

    }

    @Test
    public void TC_ADDR_001()
    {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        if(myaccpage.isAddModalDisplay())
        {
            myaccpage.setSearchAddress("5 Tràng Tiền, Hoàn Kiếm, Hà Nội");
            myaccpage.setName("Trần Thị Bảo My");
            myaccpage.setPhoneNumber("0912345678");
            myaccpage.setStreet("5 Tràng Tiền, Hoàn Kiếm, Hà Nội");

            myaccpage.clickSaveAddr();
            Assert.assertTrue(myaccpage.isAddSuccessMsgDisplayed(),"no displayed");
            Assert.assertTrue(myaccpage.isAddrInList("5 Tràng Tiền, Hoàn Kiếm, Hà Nội"),"no list");
        }
        else {
            Assert.assertTrue(false,"fail");
        }

    }

    @Test
    public void TC_ADDR_002()
    {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        if(myaccpage.isAddModalDisplay())
        {
            myaccpage.setSearchAddress("5 Tràng Tiền, Hoàn Kiếm, Hà Nội");
            myaccpage.setName("Trần Thị Bảo My");
            myaccpage.setPhoneNumber("0912345678");
            myaccpage.setStreet("5 Tràng Tiền, Hoàn Kiếm, Hà Nội");
            myaccpage.setTypeAddress("Văn phòng");

            myaccpage.clickSaveAddr();

            Assert.assertTrue(myaccpage.isAddSuccessMsgDisplayed(),"no displayed");
            Assert.assertTrue(myaccpage.isAddrInList("5 Tràng Tiền, Hoàn Kiếm, Hà Nội"),"no list");
        }
        else {
            Assert.assertTrue(false,"fail");
        }

    }

    @Test
    public void TC_ADDR_003() {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        String addr = "1 Đại Cồ Việt, Hai Bà Trưng, Hà Nội";
        if(myaccpage.isAddModalDisplay())
        {
            myaccpage.setSearchAddress(addr);
            myaccpage.setName("Trần Thị Bảo My");
            myaccpage.setPhoneNumber("0912345678");
            myaccpage.clickSetDefault();

            myaccpage.clickSaveAddr();
            Assert.assertTrue(myaccpage.isAddSuccessMsgDisplayed(),"no displayed");
            Assert.assertTrue(myaccpage.isAddrInList("1 Đại Cồ Việt"),"no list");
            Assert.assertTrue(myaccpage.isSetDefault("1 Đại Cồ Việt"),"no set default");
        }
        else {
            Assert.fail();
        }

    }
    @Test
    public void TC_ADDR_015() {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        String addr = "1 Đại Cồ Việt, Hai Bà Trưng, Hà Nội";
        if(myaccpage.isAddModalDisplay())
        {
            myaccpage.setSearchAddress(addr);
            Assert.assertTrue(myaccpage.isAutofill(),"not auto fill");
        }
        else {
            Assert.fail();
        }

    }

    @Test
    public void TC_ADDR_016()
    {
        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        myaccpage.setName("Lê Văn Cường");
        myaccpage.setPhoneNumber("0912345678");
        String addr = "1 Đại Cồ Việt, Hai Bà Trưng, Hà Nội";
        myaccpage.setStreet(addr);
        myaccpage.clickSaveAddr();

        Assert.assertTrue(myaccpage.isErrorAddrMapDisplayed());
    }

    // huy save
    @Test
    public void TC_ADDR_017() {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        String addr = "15 Lạch Tray, Ngô Quyền, Hải Phòng";
        if(myaccpage.isAddModalDisplay())
        {
            myaccpage.setSearchAddress(addr);
            myaccpage.setName("Trần Thị Bảo My");
            myaccpage.setPhoneNumber("0912345678");
            myaccpage.clickCancelAddr();

//            Assert.assertFalse(myaccpage.isAddSuccessMsgDisplayed(),"no displayed");
            Assert.assertFalse(myaccpage.isAddrInList(addr));

        }
        else {
            Assert.fail();
        }

    }

    @Test(description = "verify type dropdown")
    public void TC_ADDR_018() {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        if(myaccpage.isAddModalDisplay())
        {

            Assert.assertEquals(myaccpage.getTypeOptionsNumber(),2);
            Assert.assertEquals(myaccpage.typeAddrDefault(),"Nhà riêng");
        }
        else {
            Assert.fail();
        }
    }

    @Test(description = "verify set default checkbox")
    public void TC_ADDR_019() {

        myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        if(myaccpage.isAddModalDisplay())
        {


            Assert.assertEquals(myaccpage.isSetDefaultCBSelected(),false,
                    "Lỗi: Checkbox đã được tích mặc định!");

            myaccpage.clickSetDefault();

            Assert.assertEquals(myaccpage.isSetDefaultCBSelected(),true,
                    "Lỗi: Checkbox không đổi trạng thái!");

            myaccpage.clickSetDefault();

            Assert.assertEquals(myaccpage.isSetDefaultCBSelected(),false,
                    "Lỗi: Checkbox không đổi trạng thái!");

        }
        else {
            Assert.fail();
        }

    }




}
