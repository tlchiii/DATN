package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;

/*
* các test: 7 - 14, không có 8,15
* */

public class CheckoutGroup3Test extends BaseClass {

    private LoginPage loginpage;
    private CheckOutPage checkOutPage;

    @BeforeClass()
    public void setupCart()
    {
        try {
            driver.get(baseurl +"/login");
            loginpage = new LoginPage(driver);


            loginpage.setEmail("hoangem2357@gmail.com");
            loginpage.setPassword("123456");
            loginpage.clickBtnLogin();
//        this.createOrder();

            ShopPage shoppage = new ShopPage(driver);
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            ProductDetailPage pdp = new ProductDetailPage(driver);
            pdp.chooseSize("39");
            pdp.clickAddToCart();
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

    @Test(description = "Xác minh áp dụng voucher hợp lệ")
    public void TC_CC_007()
    {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());
        checkOutPage.chooseOrderVoucher(0);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();

        System.out.println(total - 50000);
        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),total - 50000,
                "tổng tiền chưa giảm");

    }


    //new
    @Test(description = "Xác minh không áp dụng giảm giá khi chưa chọn voucher")
    public void TC_CC_009()
    {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());

        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),total,
                "tổng tiền bị thay đổi ");

    }


    @Test(description = "Xác minh chỉ chọn 1 voucher")
    public void TC_CC_010()
    {
        checkOutPage = new CheckOutPage(driver);

        double ship = Double.parseDouble(checkOutPage.getShippingFee());
        checkOutPage.chooseShipVoucher(0);
        Assert.assertTrue(checkOutPage.isShipVoucherSelected(0));

        checkOutPage.chooseShipVoucher(1);
        Assert.assertFalse(checkOutPage.isShipVoucherSelected(0));
        Assert.assertTrue(checkOutPage.isShipVoucherSelected(1));

    }

    //ok
    @Test(description = "verify remove voucher")
    public void TC_CC_011()  {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());
        checkOutPage.chooseOrderVoucher(0);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();

        checkOutPage.chooseOrderVoucher(0);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();

        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),total,
                "chưa remove voucher");

    }

    //ok
    @Test(description = "verify ship voucher all fee")
    public void TC_CC_012()  {
        checkOutPage = new CheckOutPage(driver);

        checkOutPage.chooseShipVoucher(1);
        checkOutPage.applyShipVoucher();
        checkOutPage.acceptAlert();


        Assert.assertEquals(Double.parseDouble(checkOutPage.getNewShippingFee()),0,
                "chưa cập nhật phí ship");

    }

    //ok
    @Test(description = "verify ship voucher")
    public void TC_CC_013()
    {
        checkOutPage = new CheckOutPage(driver);

        double ship = Double.parseDouble(checkOutPage.getShippingFee());
        checkOutPage.chooseShipVoucher(0);
        checkOutPage.applyShipVoucher();
        checkOutPage.acceptAlert();


        Assert.assertEquals(Double.parseDouble(checkOutPage.getNewShippingFee()),(double) ship-20000,
                "chưa cập nhật phí ship");

    }

    //new test
    @Test(description = "Xác minh không áp dụng khi chưa chọn mã")
    public void TC_CC_014()
    {
        checkOutPage = new CheckOutPage(driver);

        double ship = Double.parseDouble(checkOutPage.getShippingFee());
        Assert.assertEquals(Double.parseDouble(checkOutPage.getShippingFee()),(double) ship,
                "phí ship bị thay đổi");
        Assert.assertEquals(Double.parseDouble(checkOutPage.getNewShippingFee()),(double) 0,
                "phí ship bị thay đổi");
    }

    //đã đổi
    @Test(description = "verify ship when change address")
    public void TC_CC_016()  {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());

        checkOutPage.chooseShipVoucher(1);
        checkOutPage.applyShipVoucher();
        checkOutPage.acceptAlert();

        checkOutPage.clickChangeAddr();
        checkOutPage.chooseNewAddr();
        checkOutPage.clickConfirmChange();

        Assert.assertEquals(Double.parseDouble(checkOutPage.getNewShippingFee()),(double) 0,
                "phí ship sai khi đổi địa chỉ");

    }

    //ok
    @Test(description = "verify ship and order voucher")
    public void TC_CC_017()  {
        checkOutPage = new CheckOutPage(driver);

        double total = Double.parseDouble(checkOutPage.getTotalPay());
        double ship = Double.parseDouble(checkOutPage.getShippingFee());
        checkOutPage.chooseOrderVoucher(0);
        checkOutPage.applyOrderVoucher();
        checkOutPage.acceptAlert();

        checkOutPage.chooseShipVoucher(1);
        checkOutPage.applyShipVoucher();
        checkOutPage.acceptAlert();


        Assert.assertEquals(Double.parseDouble(checkOutPage.getTotalPay()),total-50000-ship,
                "chưa áp dụng mã");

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
