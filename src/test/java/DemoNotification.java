import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoNotification extends Setup
{
   /* @Test
    public void notificationAlert() throws InterruptedException
    {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.findElement(By.xpath("//a[text()=\"Alert with OK \"]")).click();
        driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
        driver.switchTo().alert().accept();

    }*/
    @Test
public  void demoTask1() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.findElement(By.xpath("//a[text()=\"Alert with OK & Cancel \"]")).click();
        driver.findElement(By.xpath("//button[text()=\"click the button to display a confirm box \"]")).click();
        driver.switchTo().alert().accept();

    }
}

