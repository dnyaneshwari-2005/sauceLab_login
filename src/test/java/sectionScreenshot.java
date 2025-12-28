import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class sectionScreenshot
{
    WebDriver driver;
    @BeforeMethod
    public void set()
    {
        driver=new ChromeDriver();
    }
    @Test
    public void section() throws IOException {
    // driver.get("https://www.flipkart.com/?affid=affveve&affExtParam1=60827&affExtParam2=a5045d38d61b3b4aed740c2d41fb5362");
      driver.get("https://www.flipkart.com/");
        TakesScreenshot t=(TakesScreenshot) driver;

        WebElement w=driver.findElement(By.xpath("(//a[@class=\"_1ch8e_\"])[3]"));
        File f1 =t.getScreenshotAs(OutputType.FILE);
        File f2=new File("C:\\DemoScreenshot\\oneTime.png");

        FileHandler.copy(f1,f2);
    }
    @AfterMethod
    public void  closeApp()
    {
       // driver.close();
    }
}
