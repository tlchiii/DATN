package testCases;

import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.*;
import testBase.BaseClass;
/*
test địa chỉ, tài khoản: hoangem2357@gmail.com
* gồm các test case : 1,2,3,6
* */
public class CheckoutGroup1Test extends BaseClass {

    private LoginPage loginpage;
    private CheckOutPage checkOutPage;

    @BeforeClass()
    public void setupCart()
    {
        driver.get(baseurl +"/login");
        loginpage = new LoginPage(driver);

        loginpage.setEmail("hoangem2357@gmail.com");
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


    @Test(description = "verify default address")
    public void TC_CC_001()
    {
        checkOutPage = new CheckOutPage(driver);

        checkOutPage = new CheckOutPage(driver);
        String addr = checkOutPage.getOrderAddr();

        Assert.assertTrue(addr.contains("38 Hẻm 268 Nguyễn Văn Quá, Đông Hưng Thuận, Quận 12"),
                "Không đúng địa chỉ mặc định");
    }

    @Test(description = "verify change address")
    public void TC_CC_002()
    {
        checkOutPage = new CheckOutPage(driver);
        String addr = checkOutPage.getOrderAddr();


        checkOutPage.clickChangeAddr();
        checkOutPage.chooseNewAddr();
        checkOutPage.clickConfirmChange();

        String addrNew = checkOutPage.getOrderAddr();

        Assert.assertFalse(addr.equals(addrNew),"địa chỉ chưa thay đổi");
    }

    @Test(description = "verify change address")
    public void TC_CC_003()
    {
        checkOutPage = new CheckOutPage(driver);
        String addr = checkOutPage.getOrderAddr();


        checkOutPage.clickChangeAddr();
        checkOutPage.chooseNewAddr();
        checkOutPage.clickCancelChange();

        String addrNew = checkOutPage.getOrderAddr();

        Assert.assertTrue(addr.equals(addrNew),"địa chỉ đã thay đổi");
    }


    @Test(description = "verify add address")
    public void TC_CC_006()
    {
        checkOutPage = new CheckOutPage(driver);
        checkOutPage.clickChangeAddr();
        checkOutPage.clickAddNewAddress();

        Assert.assertTrue(checkOutPage.isAddrFormModalDisplayed());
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
