import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BlazedDemoDropDown
{
    WebDriver d;
    @BeforeMethod
    public void demoSet()
    {
        d = new ChromeDriver();
    }
    @Test
    public void testDropdown()
    {
        d.get("https://blazedemo.com/purchase.php");
       Select s2 = new Select(d.findElement(By.xpath("//select[@id=\"cardType\"]")));
       s2.selectByVisibleText("American Express");
       // s2.selectByVisibleText("American Express");
    }
    @AfterMethod
    public void appClose()

    {
        // d.close();
    }
}



