import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BlazedDemo
{
    WebDriver driver;
    @BeforeMethod
    public  void  setup()
    {
        driver=new ChromeDriver();
    }
    @Test
    public void testlogin()
    {
        driver.get("https://blazedemo.com/purchase.php");
        driver.findElement(By.xpath("//input[@id=\"inputName\"]")).sendKeys("Dnyanu");
        driver.findElement(By.xpath("//input[@id=\"address\"]")).sendKeys("Pune");
        driver.findElement(By.xpath("//input[@id=\"city\"]")).sendKeys("pune");
        driver.findElement(By.xpath("//input[@id=\"state\"]")).sendKeys("maharashtra");
        driver.findElement(By.xpath("//input[@id=\"zipCode\"]")).sendKeys("12345");
        driver.findElement(By.xpath("//input[@id=\"creditCardNumber\"]")).sendKeys("123456789");
        driver.findElement(By.xpath("//input[@id=\"creditCardMonth\"]")).sendKeys("11");
        driver.findElement(By.xpath("//input[@id=\"creditCardYear\"]")).sendKeys("2017-12-12");
        driver.findElement(By.xpath("//input[@id=\"nameOnCard\"]")).sendKeys("Johan Smith");


    }
}
