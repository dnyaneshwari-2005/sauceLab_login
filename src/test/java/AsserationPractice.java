import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class AsserationPractice extends Setup
{
    @Test
    public void loginValidation()
    {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@id=\"login-button\"]")).click();

       /* String header=driver.findElement(By.xpath("//div[text()=\"Swag Labs\"]")).getText();
        System.out.println(header);
        Assert.assertEquals(header,"Swag Labs");
        System.out.println("Nevigate Succesfully");*/

        String a=driver.findElement(By.xpath("//span[text()=\"Products\"]")).getText();
        System.out.println(a);

        Assert.assertEquals(a,"products");
        System.out.println("Navigate successfully");


    }
}
