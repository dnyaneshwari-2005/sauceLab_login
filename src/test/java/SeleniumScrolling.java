import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SeleniumScrolling
{
    WebDriver driver;

    @BeforeMethod
    public void setup()

    {
        driver=new ChromeDriver();
    }

    @Test
    public void topToBottom() {
        driver.get("https://www.selenium.dev/about/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement bottom = driver.findElement(By.xpath("(//a[text()=\"About Selenium\"])[1]"));
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);", bottom);
    }
    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }
}


