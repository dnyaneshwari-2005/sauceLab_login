import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class OrangeHRMScreenShot extends  Setup
{
    @Test
    public void demoScreenshot() throws IOException
    {
        driver.get("https://opensource-demo.orangehrmlive.com/");

        //interface
        TakesScreenshot ts=(TakesScreenshot) driver;

        //method
        File f1=ts.getScreenshotAs(OutputType.FILE);

        //path of file
        File f2=new File("C:\\DemoScreenshot\\orange.png");

        //visible your Screenshot in respective file
        FileHandler.copy(f1,f2);
    }

}
