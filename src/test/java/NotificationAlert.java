import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NotificationAlert extends  Setup
{
  /*  @Test
    public void simpleAlert() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()=\"Click for JS Alert\"]")).click();
        Thread.sleep(300);
        driver.switchTo().alert().accept();
        //Alert at=driver.switchTo().alert();
        //System.out.println(at.getText());
    }
    @Test
    public void confirmatoinAlert() throws InterruptedException
    {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()=\"Click for JS Confirm\"]")).click();
        Thread.sleep(3000);
       //driver.switchTo().alert().dismiss();
        driver.switchTo().alert().accept();

        String okButton= driver.findElement(By.xpath("//p[@id=\"result\"]")).getText();
        System.out.println(okButton);
        Assert.assertEquals(okButton,"you clicked:ok");
        System.out.println("ok successfully");
    }*/
  @Test
    public void promAlert() throws InterruptedException {
       driver.get("https://the-internet.herokuapp.com/javascript_alerts");
       driver.findElement(By.xpath("//button[text()=\"Click for JS Prompt\"]")).click();
       Thread.sleep(3000);
       driver.switchTo().alert().sendKeys("Welcome");
       Thread.sleep(2000);
      driver.switchTo().alert().accept();


    // driver.switchTo().alert().dismiss();

   }
}
