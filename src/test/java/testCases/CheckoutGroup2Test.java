package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
/*
tai khoan: chilinky521@gmail.com
địa chỉ: tài khoản chưa có địa chỉ
* các test: 4,5
* */
public class CheckoutGroup2Test extends BaseClass {

    private LoginPage loginpage;
    private CheckOutPage checkOutPage;

    @BeforeClass()
    public void setupCart()
    {
        driver.get(baseurl +"/login");
        loginpage = new LoginPage(driver);

        loginpage.setEmail("chilinky521@gmail.com");
        loginpage.setPassword("123456");
        loginpage.clickBtnLogin();
        this.createOrder();
    }

    @BeforeMethod
    public void setupCheckout()
    {
        driver.get(baseurl + "/cart/view");
        CartPage cartpage = new CartPage(driver);
        cartpage.clickBuy();
    }

    @Test(description = "verify change address")
    public void TC_CC_004()
    {
//        this.setupTest_2();
        checkOutPage = new CheckOutPage(driver);

        Assert.assertTrue(checkOutPage.isNoticeNoAddressDisplayed(),"không hiện thông báo");
        Assert.assertFalse(checkOutPage.isOrderBtnEndable());
    }

    @Test(description = "verify add address")
    public void TC_CC_005()
    {
        checkOutPage = new CheckOutPage(driver);
        checkOutPage.clickAddNowAddress();

        Assert.assertTrue(checkOutPage.isAddNowAddressModalDisplayed());
    }


    public void createOrder()
    {

        ShopPage shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        ProductDetailPage pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();

    }

    public void login(String email,String pwd)
    {
        loginpage.setEmail(email);
        loginpage.setPassword(pwd);
        loginpage.clickBtnLogin();
    }

    @AfterClass()
    public void clearCart()
    {
        driver.get(baseurl+"/cart/view");
        CartPage cartpage = new CartPage(driver);
        if (cartpage.getNumberProduct() == 0)
        {
            return;

        }
        cartpage.clearCart();
    }
}
