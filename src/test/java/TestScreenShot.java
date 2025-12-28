import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;


public class TestScreenShot extends Setup

{
    @Test
    public void demoScreenshot() throws IOException
    {
        driver.get("https://www.amazon.in/");
        //interface
        TakesScreenshot ts=(TakesScreenshot) driver;

        //method
        File f= ts.getScreenshotAs(OutputType.FILE);

        //path of file
        File f1=new File("C:\\DemoScreenshot\\shoot.png");

        //visible your Screenshot in respective file
        FileHandler.copy(f,f1);
    }

}
