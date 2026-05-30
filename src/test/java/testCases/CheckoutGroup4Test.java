package testCases;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.*;
import testBase.BaseClass;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
*
* test: 18 - 25, 28
* */

public class CheckoutGroup4Test extends BaseClass {
    private LoginPage loginpage;
    private CheckOutPage checkOutPage;

    @BeforeClass
    public void setupCart()
    {
        try {
            driver.get(baseurl +"/login");
            loginpage = new LoginPage(driver);


            loginpage.setEmail("hoangem2357@gmail.com");
            loginpage.setPassword("123456");
            loginpage.clickBtnLogin();
            this.createOrder();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @BeforeMethod
    public void setupTest()
    {

        driver.get(baseurl + "/cart/view");
        CartPage cartpage = new CartPage(driver);
        cartpage.clickBuy();

    }
    // Dép Adilette Classic

    @Test(description = "verify total")
    public void TC_CC_018()
    {
        checkOutPage = new CheckOutPage(driver);
        double sum = checkOutPage.getSumProductPrice();
        double ship = Double.parseDouble(checkOutPage.getShippingFee());

        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),sum + ship);

    }

    @Test(description = "Kiểm tra Tổng tiền khi giảm giá lớn hơn tổng hàng")
    public void TC_CC_019()
    {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());
        checkOutPage.chooseOrderVoucher(1);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();

        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),0,
                "tổng tiền chưa giảm");

    }

    @Test(description = "verify change order voucher")
    public void TC_CC_020()
    {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());
        checkOutPage.chooseOrderVoucher(2);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();


        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),(double) total-300000,
                "tổng tiền chưa giảm");

        checkOutPage.chooseOrderVoucher(1);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();

        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),(double) 0,
                "tổng tiền chưa giảm");

    }

    @Test
    public void TC_CC_021()
    {
        checkOutPage = new CheckOutPage(driver);

        Assert.assertTrue(checkOutPage.isCodChecked(),"mặc định COD chưa active");
    }

    //new
    @Test(description = "Xác minh rằng COD hoạt động")
    public void TC_CC_022()
    {
        checkOutPage = new CheckOutPage(driver);
        checkOutPage.clickPayOS();
        checkOutPage.clickCodPayment();

        Assert.assertTrue(checkOutPage.isCodChecked(),"lỗi: COD chưa active");
    }

    @Test(description = "Xác minh Payos mặc định unactive")
    public void TC_CC_023()
    {
        checkOutPage = new CheckOutPage(driver);

        boolean status = checkOutPage.isPayOSChecked();
        Assert.assertFalse(status,"lỗi: mặc định PayOS đã active");
    }

    @Test
    public void TC_CC_024()
    {
        checkOutPage = new CheckOutPage(driver);

        checkOutPage.clickPayOS();
        Assert.assertTrue(checkOutPage.isPayOSChecked(),"lỗi: PAYOS chưa active");
    }

    @Test
    public void TC_CC_025()
    {
        checkOutPage = new CheckOutPage(driver);

        checkOutPage.clickPayOS();
        Assert.assertFalse(checkOutPage.isCodChecked(),"COD chưa unactive");
        Assert.assertTrue(checkOutPage.isPayOSChecked(),"PAYOS chưa active");
    }

    @Test
    public void TC_CC_028()
    {
        try {
            checkOutPage = new CheckOutPage(driver);

            checkOutPage.clickPayOS();

            Assert.assertTrue(checkOutPage.isPayOSChecked(),"PAYOS chưa active");

            // Lưu lại ID của tab hiện tại (tab gốc)
            String originalWindow = driver.getWindowHandle();
            checkOutPage.clickBtnOrder();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            // Lấy tất cả các Window Handles (ID của các tab)
            Set<String> allWindows = driver.getWindowHandles();
            List<String> idList = new ArrayList<String>(allWindows);
            String childID = idList.get(1);
            driver.switchTo().window(childID);

            Assert.assertTrue(driver.getCurrentUrl().contains("pay.payos.vn"));
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @AfterClass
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

    public void createOrder()
    {

        ShopPage shoppage = new ShopPage(driver);
        shoppage.setProductName("Dép Adilette Classic");
        shoppage.clickSearch();
        shoppage.clickProduct();

        ProductDetailPage pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.chooseSize("39");
        pdp.clickAddToCart();
    }
}
