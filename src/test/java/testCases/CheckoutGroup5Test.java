package testCases;

import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.*;
import testBase.BaseClass;

/*
* gồm test: 8,15,26,27
* chỉ cần setup giỏ hàng 1 lần
* sản phẩm: Dép Quai Ngang Thời Trang
* */
public class CheckoutGroup5Test extends BaseClass {

    private LoginPage loginpage;
    private CheckOutPage checkOutPage;

    @BeforeMethod
    public void setupOrder()
    {
        try {
            driver.get(baseurl +"/login");
            loginpage = new LoginPage(driver);

            loginpage.setEmail("hoangem2357@gmail.com");
            loginpage.setPassword("123456");
            loginpage.clickBtnLogin();

            ShopPage shoppage = new ShopPage(driver);
            shoppage.setProductName("Dép Quai Ngang Thời Trang");
            shoppage.clickSearch();
            shoppage.clickProduct();

            ProductDetailPage pdp = new ProductDetailPage(driver);
            pdp.chooseSize("39");
            pdp.clickAddToCart();
            pdp.clickCartIcon();

            CartPage cartpage = new CartPage(driver);
            cartpage.clickBuy();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Test(description = "Xác minh điều kiện đơn hàng")
    public void TC_CC_008() {
        try {
            checkOutPage = new CheckOutPage(driver);

            checkOutPage.chooseOrderVoucher(0);
            checkOutPage.applyOrderVoucher();

            String msg = checkOutPage.getAlertMessage();
            checkOutPage.acceptAlert();
            //thong báo đơn hàng chưa đạt điều kiện tối thiểu
            Assert.assertTrue(msg.contains("Đơn hàng chưa đủ điều kiện áp dụng voucher này!"),
                    msg+"");

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @Test(description = "xác minh điều kiện free ship")
    public void TC_CC_015()
    {
        try {
            checkOutPage = new CheckOutPage(driver);

            checkOutPage.chooseShipVoucher(0);
            checkOutPage.applyShipVoucher();

            String msg = checkOutPage.getAlertMessage();
            checkOutPage.acceptAlert();

            //thong báo đơn hàng chưa đạt điều kiện tối thiểu
            Assert.assertTrue(msg.contains("Đơn hàng chưa đủ điều kiện áp dụng voucher này!"),
                    msg+"");
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }
    @Test(description = "order success apply voucher")
    public void TC_CC_026()
    {
        try {
            checkOutPage = new CheckOutPage(driver);

            checkOutPage.chooseOrderVoucher(2);
            checkOutPage.applyOrderVoucher();
            checkOutPage.acceptAlert();

            checkOutPage.chooseShipVoucher(1);
            checkOutPage.applyShipVoucher();
            checkOutPage.acceptAlert();

            checkOutPage.clickBtnOrder();

            String msg = checkOutPage.getAlertMessage();
            checkOutPage.acceptAlert();

            Assert.assertTrue(msg.contains("Đặt hàng thành công!"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/order"));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @Test(description = "order success by cod")
    public void TC_CC_027()
    {
        try {
            checkOutPage = new CheckOutPage(driver);
            checkOutPage.clickBtnOrder();

            String msg = checkOutPage.getAlertMessage();
            checkOutPage.acceptAlert();

            Assert.assertTrue(msg.contains("Đặt hàng thành công!"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/order"));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    @AfterMethod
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
