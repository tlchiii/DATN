package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.ShopPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class AddressDDT extends BaseClass {

    @BeforeMethod
    public void setupAdddress()
    {
        try {
            driver.get(baseurl +"/login");
            LoginPage loginpage = new LoginPage(driver);

            loginpage.setEmail("avan61141@gmail.com");
            loginpage.setPassword("test@123");
            loginpage.clickBtnLogin();

            ShopPage shoppage = new ShopPage(driver);
            shoppage.loading();
            Thread.sleep(1000);
            shoppage.clickMyAccount();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    //test 4--> 14
    @Test(dataProvider = "AddressData", dataProviderClass = DataProviders.class)
    public void TC_ADDR_DDT(String name, String phone, String erroType)
    {
        MyAccountPage myaccpage = new MyAccountPage(driver);
        myaccpage.clickMyAddress();
        myaccpage.clickAddNew();

        myaccpage.setName(name);
        myaccpage.setPhoneNumber(phone);
        myaccpage.clickSaveAddr();

        if(erroType.equals("nameRequired"))
        {
            Assert.assertEquals(myaccpage.getInputNameMessage(),"Vui lòng điền vào trường này.");
        }
        else if (erroType.equals("phoneRequired"))
        {
            Assert.assertEquals(myaccpage.getPhoneEmptyMessage(),"Vui lòng điền vào trường này.");
        }
        else if (erroType.equals("phonePattern"))
        {
            Assert.assertFalse(myaccpage.isPhoneInvalid(),"Không báo lỗi định dạng");
            Assert.assertEquals(myaccpage.getPhoneFomatMessage(),
                    "Số điện thoại phải là 10 số và bắt đầu bằng 0");
        } else if (erroType.equals("phoneBound"))
        {
            Assert.assertTrue(myaccpage.isPhoneInvalid(),"Không báo lỗi định dạng");
        } else {
            System.out.println(erroType);
            Assert.fail("fail....");
        }

    }
}
