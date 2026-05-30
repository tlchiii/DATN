package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import testBase.BaseClass;
import utilities.DataProviders;

public class SearchTest extends BaseClass {

    private HomePage homepage;
    @BeforeMethod
    public void setupSearch()
    {
        homepage = new HomePage(driver);
        driver.get("http://localhost:8081/");
    }


    @Test(description = "verify Search By KeyBoard")
    public void TC_SEARCH_007() {

        try {
            homepage.setProductSearch("Thể thao");
            homepage.clickSeach();

            String displayedProductName = homepage.getFirstProductName();

            System.out.println(displayedProductName.toLowerCase());
            Assert.assertTrue(displayedProductName.toLowerCase().contains("thể thao"));

        } catch (Exception e) {
            Assert.fail("Lỗi .....");
        }

    }

    @Test(description = "verify Search witch blank space")
    public void TC_SEARCH_009()  {
        homepage.setProductSearch("  ");
        homepage.clickSeach();

        Assert.assertEquals(homepage.getBlankSpaceMessage(),
                "Vui lòng không chỉ nhập khoảng trắng");
    }

    @Test(description = "verify Search Witch Empty Input")
    public void TC_SEARCH_008() {
        homepage.clickSeach();

        Assert.assertEquals(homepage.getEmptyMessage(),
                "Vui lòng điền vào trường này.");

    }
}
