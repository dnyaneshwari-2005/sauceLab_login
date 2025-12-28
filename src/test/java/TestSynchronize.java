import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestSynchronize
{
    WebDriver driver;
    @BeforeMethod
    public void setup()
    {
        driver=new ChromeDriver();
    }
    @Test
    public void testlogin() throws  InterruptedException
    {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(300);
        driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[@class=\"oxd-userdropdown-tab\"]")).click();
        driver.findElement(By.xpath("//a[text()=\"Logout\"]")).click();
    }
    @AfterMethod
    public void closeapp()
    {
        //driver.close();
    }
}
