package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import pageObjects.*;
import testBase.BaseClass;

public class CancelOrderTest extends BaseClass {

    private LoginPage loginpage;
    private ShopPage shoppage;
    private MyOrderPage orderpage;

    @BeforeMethod
    public void setupCancel()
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

    @Test
    public void TC_CC_001()
    {

        orderpage = new MyOrderPage(driver);
        Assert.assertTrue(orderpage.isCancelBtnClickable(),"button cancel khong hoạt động");
    }

    @Test
    public void TC_ORDER_002()
    {
        orderpage = new MyOrderPage(driver);

        orderpage.clickCancelBtn();
        orderpage.acceptAlret();
        String msg = orderpage.getAlertMsg();
        orderpage.acceptAlret();

        Assert.assertEquals(msg,"Hủy đơn hàng thành công!",
                "sai message - "+ msg);
    }

    @Test
    public void TC_ORDER_003()
    {
        try {
            orderpage = new MyOrderPage(driver);

            Thread.sleep(500);
            int badgeCanceled = orderpage.getBadgeCanceled();
            int badgeOrdered = orderpage.getBadgeWaitConfirm();

            orderpage.clickCancelBtn();
            orderpage.acceptAlret();
            orderpage.acceptAlret();

            System.out.println(badgeOrdered + " - " + badgeCanceled);

            Thread.sleep(500);
            int canceledNew = orderpage.getBadgeCanceled();
            int numOrderedNew = orderpage.getBadgeWaitConfirm();
            System.out.println(numOrderedNew + " - " + canceledNew);

            Assert.assertEquals(numOrderedNew,badgeOrdered-1,
                    "số lượng trưa giảm");
            Assert.assertEquals(canceledNew,badgeCanceled+1,
                    "số lượng hủy trưa tăng");
        } catch (Exception e) {
            Assert.fail();
        }
    }

    @Test
    public void TC_ORDER_004()
    {
        try {
            orderpage = new MyOrderPage(driver);
            String id = orderpage.getOrderID();
            Thread.sleep(500);
            int badgeOrdered = orderpage.getBadgeWaitConfirm();

            orderpage.clickCancelBtn();
            orderpage.cancelAlret();

            int numOrderedNew = orderpage.getBadgeWaitConfirm();
            Assert.assertFalse(orderpage.isOrderDeleted(id));
            Assert.assertEquals(numOrderedNew,badgeOrdered,
                    "số lượng giảm");

        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }

    }

    @Test
    public void TC_ORDER_005()
    {
        orderpage = new MyOrderPage(driver);
        String id = orderpage.getOrderID();

        orderpage.clickDetailBtn();
        Assert.assertTrue(driver.getCurrentUrl().contains("order-detail/" + id),
                "không chuyển hướng sang chi tiết");

    }

    public void createOrder()
    {
        try {
            shoppage = new ShopPage(driver);
            shoppage.setProductName("Giày Thể Thao Running Pro");
            shoppage.clickSearch();
            shoppage.clickProduct();

            ProductDetailPage pdp = new ProductDetailPage(driver);
            pdp.chooseSize("39");
            pdp.clickBuyNow();

            CheckOutPage ckp = new CheckOutPage(driver);
            ckp.clickBtnOrder();
            ckp.acceptAlert();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public void login(String email,String pwd)
    {
        loginpage.setEmail(email);
        loginpage.setPassword(pwd);
        loginpage.clickBtnLogin();
    }



}

