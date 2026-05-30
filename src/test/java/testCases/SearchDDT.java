package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import testBase.BaseClass;
import utilities.DataProviders;

public class SearchDDT extends BaseClass {
    private HomePage homepage;
    @BeforeMethod
    public void setupSearch()
    {
        homepage = new HomePage(driver);
        driver.get("http://localhost:8081/");
    }

    @Test(dataProvider = "SearchData", dataProviderClass = DataProviders.class)
    public void SearchProductDDT(String proname,String type,String exp)  {

        try {
            homepage.setProductSearch(proname);
            homepage.clickSeach();

            if(type.equals("valid"))
            {

                String displayedProductName = homepage.getFirstProductName();
                if(displayedProductName.toLowerCase().contains(exp))
                {
                    Assert.assertTrue(true);
                }
                else Assert.assertTrue(false);

            }
            else if (type.equals("invalid"))
            {
                Assert.assertTrue(homepage.isNoProductNoticeDisplayed());
            }

        } catch (Exception e) {
            Assert.fail();
        }

    }
}
