package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.*;
import testBase.BaseClass;

public class BuyInCartTest extends BaseClass {

    private ProductDetailPage pdp;
    private LoginPage loginpage;
    private ShopPage shoppage;
    private CartPage cartpage;

    @BeforeMethod
    public void setupCart()
    {
        driver.get(baseurl +"/login");
        loginpage = new LoginPage(driver);

    }

    @Test
    public void TC_CART_017()
    {
        this.login("chilinky521@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickBuy();

        Assert.assertTrue(cartpage.isEmptyToastDisplayed());
    }

    @Test
    public void TC_CART_018()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Training All Day");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickSelectAll();
        cartpage.clickBuy();

        Assert.assertTrue(cartpage.isEmptyToastDisplayed());
    }

    @Test
    public void TC_CART_019()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Running Pro");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();

        shoppage.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickBuy();

        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"));
    }

    @Test(description = "buy a part of cart")
    public void TC_CART_020()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Training All Day");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickCheckBoxSelectItem(1);
        cartpage.clickBuy();

        CheckOutPage ckop = new CheckOutPage(driver);
        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"));
    }

    @Test(description = "buy all product in cart")
    public void TC_CART_021()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Training All Day");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickBuy();


        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"));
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
        driver.get("http://localhost:8081/cart/view");
        cartpage = new CartPage(driver);
        if (cartpage.getNumberProduct() > 0) {
            cartpage.clearCart();
        }

    }
}
