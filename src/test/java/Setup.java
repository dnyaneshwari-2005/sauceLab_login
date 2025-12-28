import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Setup
{
    WebDriver driver;
    @BeforeMethod
    public void demoSetup()
    {
        driver=new ChromeDriver();
    }
    @AfterMethod
    public void  closeApp()
    {
        //driver.close();
    }
}
