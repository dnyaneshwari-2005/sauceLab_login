import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoScrolling
{
    WebDriver driver;

    @BeforeMethod
    public void setup()

    {
        driver=new ChromeDriver();
    }
    @Test
    public void scrolltest()
    {
        driver.get("https://www.selenium.dev/documentation/webdriver/");

        //scrolling particular section
        JavascriptExecutor js=(JavascriptExecutor) driver;
        WebElement section=driver.findElement(By.xpath("//a[text()=\"Web elements\"]"));

        js.executeScript("arguments[0].scrollIntoView(true);",section);
    }
    @Test
    public void topToBottom() {
       /* driver.get("https://www.selenium.dev/documentation/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement bottom = driver.findElement(By.xpath("(//a[text()=\"About Selenium\"])[1]"));
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);", bottom);*/


    }

    @Test
    public void BottomToTop() throws InterruptedException {
        driver.get("https://www.selenium.dev/documentation/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement bottom = driver.findElement(By.xpath("(//a[text()=\"About Selenium\"])[1]"));
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);", bottom);


        Thread.sleep(3000);
        js.executeScript("window.scrollTo(0,0);");
    }

    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }
}
