package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.*;
import testBase.BaseClass;

public class ProductDetailUserTest extends BaseClass {

    private ProductDetailPage pdp;
    private LoginPage loginpage;
    private ShopPage shoppage;

    @BeforeMethod
    public void setupTest()
    {
        this.clearCart();
        driver.get(baseurl +"/login");

        loginpage = new LoginPage(driver);

        //avan61141@gmail.com
        loginpage.setEmail("hoangem2357@gmail.com");
        loginpage.setPassword("123456");
        loginpage.clickBtnLogin();

        shoppage = new ShopPage(driver);

    }

    @Test(description = "verify add to cart no choose size")
    public void TC_PDP_005() {
        try {
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            pdp = new ProductDetailPage(driver);

            Assert.assertFalse(pdp.isAddToCartEnable());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Test(description = "verify Add To Cart Size Out Of Stock")
    public void TC_PDP_006()  {
        try {
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            pdp = new ProductDetailPage(driver);
            pdp.chooseSize("42");

            Assert.assertFalse(pdp.isAddToCartEnable());

        } catch (Exception e) {
            Assert.fail("Lỗi: " + e.getMessage());
        }

    }

    @Test(description = "add to cart success")
    public void TC_PDP_007() {
        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        Assert.assertEquals(pdp.isToastAppear(),true);
        Assert.assertEquals(pdp.getCartBadge(),1);

    }

    //verify buy now

    @Test(description = "verify click BuyNow")
    public void TC_PDP_008() {
        try {
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            pdp = new ProductDetailPage(driver);
            pdp.chooseSize("38");
            pdp.clickBuyNow();

            CheckOutPage cp = new CheckOutPage(driver);
            String url = driver.getCurrentUrl();
            Assert.assertTrue(url.contains("payment"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test(description = "verify Buy Now No Choose Size")
    public void TC_PDP_009()
    {
        try {
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            pdp = new ProductDetailPage(driver);

            Assert.assertEquals(pdp.isBuyNowEnable(),false);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test(description = "verify Buy Now Size Out Of Stock")
    public void TC_PDP_010()  {

        try {
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            pdp = new ProductDetailPage(driver);
            pdp.chooseSize("42");

            Assert.assertFalse(pdp.isBuyNowEnable());

        } catch (Exception e) {

            Assert.fail("Lỗi: " + e.getMessage());
        }

    }

    @Test(description = "verify Liked Product")
    public void TC_PDP_013()  {
//        try {
//            shoppage.setProductName("Giày Thể Thao Nam");
//            shoppage.clickSearch();
//            shoppage.clickProduct();
//
//            pdp = new ProductDetailPage(driver);
//            pdp.clickLike();
//
//            Assert.assertEquals(pdp.getWishListCount(),1);
//
//        } catch (Exception e) {
//            Assert.fail();
//        }

        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.clickLike();

        SoftAssert sa = new SoftAssert();
        sa.assertEquals(pdp.getWishListCount(),1);
        pdp.clickLike();

        sa.assertAll();
    }

    @Test(description = "verify UnLiked Product")
    public void TC_PDP_014()
    {
        try {
            shoppage.setProductName("Giày Thể Thao Nam");
            shoppage.clickSearch();
            shoppage.clickProduct();

            pdp = new ProductDetailPage(driver);

            System.out.println(pdp.getWishListCount());

            pdp.clickLike();
            pdp.clickLike();

            int num = pdp.getWishListCount();
            Assert.assertEquals(num,0);

        } catch (Exception e) {
            Assert.fail("Lỗi: " + e.getMessage());
        }
    }

    public void clearCart()
    {
        driver.get(baseurl+"/cart/view");
        CartPage cartpage = new CartPage(driver);
        if (cartpage.getNumberProduct() > 0)
        {
            cartpage.clearCart();
        }
    }

    @AfterClass
    public void clearCarts()
    {
        driver.get(baseurl+"/cart/view");
        CartPage cartpage = new CartPage(driver);
        if (cartpage.getNumberProduct() > 0)
        {
            cartpage.clearCart();
        }
    }
}
