import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.util.List;

public class DemoMouseOver extends  Setup
{
  @Test(priority = 1)
  public void mouseAction()
    {
       driver.get("https://vinothqaacademy.com/");
        Actions act=new Actions(driver);
        WebElement self=driver.findElement(By.xpath("(//a[text()=\"Self Paced Video Course\"])[2]"));
        WebElement about=driver.findElement(By.xpath("(//a[text()=\"About Me & Feedback\"])[2]"));

       // act.moveToElement(self).build().perform();
        act.moveToElement(self).moveToElement(about).build().perform();

    }

    @Test(priority = 2)
    public void rightclick() throws InterruptedException {
        driver.get("https://vinothqaacademy.com/mouse-event/");


        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
        Thread.sleep(2000);
        Actions a=new Actions(driver);
        WebElement rt=driver.findElement(By.xpath("//button[@id=\"rightclick\"]"));
        a.contextClick(rt).perform();

    }
    @Test(priority = 3)
    public void doubleclick() throws InterruptedException
    {
        driver.get("https://vinothqaacademy.com/mouse-event");

        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
        Thread.sleep(3000);

        Actions an=new Actions(driver);
        WebElement dClick = driver.findElement(By.xpath("//button[@id=\"dblclick\"]"));
        an.doubleClick(dClick).perform();
    }

    @Test(priority = 4)
    public void dragDrop()
    {
        driver.get("https://testautomationcentral.com/demo/drag_and_drop.html");
        Actions at= new Actions(driver);

        WebElement source =driver.findElement(By.xpath("//div[@id=\"draggable\"]"));
        WebElement target=driver.findElement(By.xpath("//div[@id=\"droppable\"]"));
        at.dragAndDrop(source,target).perform();
    }
}
