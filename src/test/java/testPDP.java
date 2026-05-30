import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class testPDP {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("http://localhost:8081/product/details/1");

        List<WebElement> btns = driver.findElements(By.xpath("//div[@id='size-buttons']//button"));

        System.out.println(btns.size());
        System.out.println(btns.get(0).getText());

        WebElement count = driver.findElement(By.xpath("//span[@class='cart-badge']"));
        System.out.println(count.getText());

        driver.quit();
    }
}
