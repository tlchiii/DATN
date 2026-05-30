package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.ProductDetailPage;
import testBase.BaseClass;

public class ProductDetailTest extends BaseClass {

    private ProductDetailPage pdp;
    private LoginPage loginpage;

    @BeforeMethod
    public void setUpPD()
    {
        pdp = new ProductDetailPage(driver);
        driver.get("http://localhost:8081/product/details/1");

    }

    @Test(description = "verify Decrease Quantity")
    public void TC_PDP_001() {
        pdp.chooseSize("38");
        pdp.clickMinus();

        Assert.assertEquals(Integer.parseInt(pdp.getQuantity()), 1);
    }

    @Test(description = "verify Increase Quantity")
    public void TC_PDP_002()  {
        try {
            pdp.chooseSize("38");
            pdp.clickPlus();

            Assert.assertEquals(Integer.parseInt(pdp.getQuantity()),2);
        } catch (Exception e) {
            Assert.fail();
        }

    }

    @Test(description = "verify Increase Quantity To Max")
    public void TC_PDP_003() {
        pdp.chooseSize("41");

        int stock = 6;
        while(stock > 0) {
            pdp.clickPlus();
            stock--;
        }
        Assert.assertEquals(pdp.getAlertMesage(),"Chỉ còn 6 sản phẩm trong kho!");
        pdp.alertConfirm();
    }

    @Test
    public void TC_PDP_004()
    {
        try {
            pdp.chooseSize("38");
            pdp.clickPlus();

            Double total = Double.parseDouble(pdp.getTongTien());
            Assert.assertEquals(total,1890000*2);

        } catch (Exception e) {
            Assert.fail();
        }
    }

    @Test(description = "verify Add To Cart No Login")
    public void TC_PDP_008() {
        try {
            pdp.chooseSize("38");
            pdp.clickAddToCart();

            Assert.assertTrue(driver.getCurrentUrl().contains("login"));

        } catch (Exception e) {
            Assert.fail();
        }

    }

    @Test(description = "verify click Buy now no login")
    public void TC_PDP_012()  {

        try {
            pdp.chooseSize("38");
            pdp.clickBuyNow();

            Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        } catch (Exception e) {
            Assert.fail();
        }
    }

    @Test(description = "verify click like product no login")
    public void TC_PDP_015()
    {
        try {
            pdp.clickLike();

            Assert.assertTrue(pdp.isWishListToastDisplayed());

        } catch (Exception e) {
            Assert.fail();
        }

    }

    @AfterClass
    public void clearCart()
    {
        driver.get(baseurl+"/cart/view");
        CartPage cartpage = new CartPage(driver);
        if (cartpage.getNumberProduct() > 0)
        {
            cartpage.clearCart();
        }
    }
}
