package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.CartPage;
import pageObjects.LoginPage;
import pageObjects.ProductDetailPage;
import pageObjects.ShopPage;
import testBase.BaseClass;

public class TotalCartTest extends BaseClass {

    private ProductDetailPage pdp;
    private LoginPage loginpage;
    private ShopPage shoppage;
    private CartPage cartpage;

    @BeforeMethod
    public void setupCart()
    {
        driver.get(baseurl +"/login");
        loginpage = new LoginPage(driver);
        loginpage.setEmail("hoangem2357@gmail.com");
        loginpage.setPassword("123456");
        loginpage.clickBtnLogin();

        shoppage = new ShopPage(driver);
    }

    @Test(description = "gio hàng có nhiều sản phẩm")
    public void TC_CART_011()
    {
        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
//        System.out.println(cartpage.getTotal() + " - " + cartpage.calToTalPrice());

        Assert.assertEquals(cartpage.getTotal(),cartpage.calToTalPrice());
    }

    @Test
    public void TC_CART_012() throws InterruptedException {
        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();
        Thread.sleep(1000);

        cartpage = new CartPage(driver);
        cartpage.clickCheckBoxSelectItem(1);
//        System.out.println(cartpage.getTotal() + " - " + cartpage.calToTalPrice());

        Assert.assertEquals(cartpage.getTotal(),(double)1890000);
    }

    @Test(description = "uncheck select all")
    public void TC_CART_013()
    {
        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickSelectAll();
//        System.out.println(cartpage.getTotal() + " - " + cartpage.calToTalPrice());

        Assert.assertEquals(cartpage.getTotal(),0);
    }

    @Test(description = "cart empty")
    public void TC_CART_014()
    {
        shoppage.clickCartIcon();
        cartpage = new CartPage(driver);
//        System.out.println(cartpage.getTotal() + " - " + cartpage.calToTalPrice());

        Assert.assertEquals(cartpage.getTotal(),(double) 0);
    }

    @Test
    public void TC_CART_015()
    {
        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Training All Day");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickPlusProduct(1);
//        System.out.println(cartpage.getTotal() + " - " + cartpage.calToTalPrice());
        Double total = cartpage.getTotal();
        Assert.assertEquals(total,(double) 1750000*2);
    }

    @Test
    public void TC_CART_016()
    {
        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Training All Day");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickPlus();
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickMinusProduct(1);
//        System.out.println(cartpage.getTotal() + " - " + cartpage.calToTalPrice());
        Double total = cartpage.getTotal();
        Assert.assertEquals(total,(double) 1750000);
    }

    public void login(String email,String pwd)
    {
        loginpage.setEmail(email);
        loginpage.setPassword(pwd);
        loginpage.clickBtnLogin();
    }


    @AfterMethod
    public void clearCart()
    {
        if (cartpage.getNumberProduct() > 0)
        {
            cartpage.clearCart();
        }

    }
}
