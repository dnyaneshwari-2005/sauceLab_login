import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class HandleCheckbox extends Setup
{
    @Test
    public void checkbox()
    {
        driver.get("https://testautomationpractice.blogspot.com/");

        JavascriptExecutor js =(JavascriptExecutor) driver;
        WebElement country =driver.findElement(By.xpath("//label[text()=\"Address:\"]"));
        js.executeScript("arguments[0].scrollIntoView(true);",country);

        driver.findElement(By.xpath("//input[@id=\"tuesday\"]")).click();

        List<WebElement>options=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and  @ type=\"checkbox\"]"));

        for(int i=0; i<options.size(); i++)
        {
            options.get(i).click();
        }

        for (WebElement cb :options)
        {
            cb.click();
        }

        //check 1-3 checkboxes
        for (int i=0; i<3; i++)
        {
            options.get(i).click();
        }

        //midle of 3
        for (int i=3; i<6; i++)
        {
            options.get(i).click();
        }
    }
}
