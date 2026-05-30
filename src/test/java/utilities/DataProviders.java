package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getLoginData() throws IOException {
        String path = ".\\\\testData\\\\TestData.xlsx";

        ExcelUtility excel = new ExcelUtility(path);

        int totalrows = excel.getRownCount("login");
        int totalcells = excel.getCellCount("login",1);

        String data[][] = new String[totalrows][totalcells-1];

        for(int i=1; i<= totalrows;i++)
        {
            for(int j=0; j< totalcells-1; j++)
            {
                data[i-1][j] = excel.getCellData("login",i,j);
            }
        }

        return data;
    }

    @DataProvider(name = "SearchData")
    public String[][] getSearchData() throws IOException {
        String path = ".\\\\testData\\\\TestData.xlsx";

        ExcelUtility excel = new ExcelUtility(path);

        int totalrows = excel.getRownCount("search");
        int totalcells = excel.getCellCount("search",1);

        String data[][] = new String[totalrows][totalcells-1];

        for(int i=1; i<= totalrows;i++)
        {
            for(int j=0; j< totalcells-1; j++)
            {
                data[i-1][j] = excel.getCellData("search",i,j);
            }
        }

        return data;
    }

    @DataProvider(name = "AddressData")
    public String[][] getAddressData() throws IOException {
        String path = ".\\\\testData\\\\TestData.xlsx";

        ExcelUtility excel = new ExcelUtility(path);

        int totalrows = excel.getRownCount("addr");
        int totalcells = excel.getCellCount("addr",1);

        String data[][] = new String[totalrows][totalcells-1];

        for(int i=1; i<= totalrows;i++)
        {
            for(int j=0; j< totalcells-1; j++)
            {
                data[i-1][j] = excel.getCellData("addr",i,j);
            }
        }

        return data;
    }
}
