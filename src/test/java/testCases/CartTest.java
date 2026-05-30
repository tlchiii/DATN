package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.CartPage;
import pageObjects.LoginPage;
import pageObjects.ProductDetailPage;
import pageObjects.ShopPage;
import testBase.BaseClass;

public class CartTest extends BaseClass {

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

    //add to cart
    @Test(description = "Add one product with empty cart")
    public void TC_CART_001()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);

        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        Assert.assertTrue(driver.getCurrentUrl().contains("/details"));

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.clickCartIcon();
        cartpage = new CartPage(driver);

        Assert.assertTrue(driver.getCurrentUrl().contains("/cart"));
        Assert.assertEquals(cartpage.getNumberProduct(),1);
        Assert.assertEquals(cartpage.getProductName(1),"Giày Thể Thao Nam");
        Assert.assertEquals(cartpage.getCartBadge(),1);

    }

    // dependsOnMethods = {"TC_CART_001"}
    @Test(description = "Add one product have in cart")
    public void TC_CART_002()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Nam");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.clickCartIcon();
        cartpage = new CartPage(driver);

        Assert.assertEquals(cartpage.getNumberProduct(),1);
        Assert.assertEquals(cartpage.getProQuantity(1),2);
        Assert.assertEquals(cartpage.getCartBadge(),1);
    }

    // dependsOnMethods = {"TC_CART_001"}
    @Test(description = "add product many product")
    public void TC_CART_003()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);

        shoppage.setProductName("Giày Training All Day");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("40");
        pdp.clickAddToCart();


        pdp.clickCartIcon();
        cartpage = new CartPage(driver);

        SoftAssert sa = new SoftAssert();
        sa.assertEquals(cartpage.getNumberProduct(),2);
        clearCart();

        sa.assertAll();

        sa.assertAll();
    }

    //update quantity
    @Test(description = "Decrease quantity product by click minus")
    public void TC_CART_004()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Giày Thể Thao Running Pro");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();
        pdp.clickAddToCart();

        pdp.clickCartIcon();
        cartpage = new CartPage(driver);
        cartpage.clickMinusProduct(1);


        SoftAssert sa = new SoftAssert();
        sa.assertEquals(cartpage.getProQuantity(1),1);

        Double subtotal = Double.parseDouble(cartpage.getSubtotal(1));
        sa.assertEquals(subtotal,(double) 2350000);
        clearCart();

        sa.assertAll();
    }

    @Test(description = "verify không thể giảm khi sl bằng 1")
    public void TC_CART_005()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Dép Adilette Classic");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();
        cartpage = new CartPage(driver);
        cartpage.clickMinusProduct(1);


        SoftAssert sa = new SoftAssert();
        sa.assertEquals(cartpage.getProQuantity(1),1);
        clearCart();

        sa.assertAll();

    }

    @Test(description = "Increase quantity product by click Plus")
    public void TC_CART_006()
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
        cartpage.clickPlusProduct(1);

        SoftAssert sa = new SoftAssert();
        sa.assertEquals(cartpage.getProQuantity(1),2);

        Double subtotal = Double.parseDouble(cartpage.getSubtotal(1));
        sa.assertEquals(subtotal,(double) 1750000*2);
        clearCart();

        sa.assertAll();
    }

    @Test()
    public void TC_CART_007()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);
        shoppage.setProductName("Dép Adilette Classic");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("38");
        pdp.clickAddToCart();

        pdp.clickCartIcon();
        cartpage = new CartPage(driver);
        int num = 3;
        while(num >0)
        {
            cartpage.clickPlusProduct(1);
            num--;
        }

        SoftAssert sa = new SoftAssert();
        sa.assertTrue(cartpage.isOutOfStockMessageDisplayed());
        sa.assertEquals(cartpage.getProQuantity(1),3);
        clearCart();

        sa.assertAll();
    }



    //delete product from cart
    @Test(description = "verify delete prodcuct in cart")
    public void TC_CART_008()
    {
        this.login("hoangem2357@gmail.com","123456");

        shoppage = new ShopPage(driver);

        shoppage.setProductName("Dép Adilette Classic");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.chooseSize("40");
        pdp.clickAddToCart();
        pdp.clickCartIcon();

        cartpage = new CartPage(driver);

        int products = cartpage.getNumberProduct();
        int cartbadge = cartpage.getCartBadge();

        cartpage.clickDeleteProduct(1);
        cartpage.acceptDeleteAlert();


        SoftAssert sa = new SoftAssert();
        sa.assertTrue(cartpage.isToastDeleteDisplayed(),"không hiện thong bao");
        sa.assertEquals(cartpage.getNumberProduct(),products-1,
                "sản phẩm không xóa khỏi giỏ hàng");
        sa.assertEquals(cartpage.getCartBadge(),cartbadge-1);
        clearCart();
        sa.assertAll();
    }

    @Test(description = "verify delete final procuct in cart")
    public void TC_CART_009()
    {
        this.login("chilinky521@gmail.com","123456");
        shoppage.setProductName("Dép Adilette Classic");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickDeleteProduct(1);
        cartpage.acceptDeleteAlert();


        SoftAssert sa = new SoftAssert();
        sa.assertTrue(cartpage.isToastDeleteDisplayed(),"khong hien thi thong bao");
        sa.assertEquals(cartpage.getEmptyCartMessage(),
                "Giỏ hàng của bạn chưa có sản phẩm nào!");
        sa.assertEquals(cartpage.getCartBadge(),0);

        sa.assertAll();
    }

    @Test(description = "cancel alert confirm delete")
    public void TC_CART_010()
    {
        this.login("chilinky521@gmail.com","123456");
        shoppage.setProductName("Dép Adilette Classic");
        shoppage.clickSearch();
        shoppage.clickProduct();

        pdp = new ProductDetailPage(driver);
        pdp.chooseSize("39");
        pdp.clickAddToCart();

        pdp.clickCartIcon();

        cartpage = new CartPage(driver);
        cartpage.clickDeleteProduct(1);
        cartpage.dismissDeleteAlert();

        SoftAssert sa = new SoftAssert();
        sa.assertEquals(cartpage.getNumberProduct(),1);
        clearCart();
//        Assert.assertEquals(cartpage.getNumberProduct(),1);

        sa.assertAll();
    }

    public void login(String email,String pwd)
    {
        loginpage.setEmail(email);
        loginpage.setPassword(pwd);
        loginpage.clickBtnLogin();
    }

    public void clearCart()
    {
        if (cartpage.getNumberProduct() > 0)
        {
            cartpage.clearCart();
        }

    }
}
