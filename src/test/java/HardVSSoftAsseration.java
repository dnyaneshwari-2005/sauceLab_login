import org.testng.Assert;
import org.testng.annotations.Test;

public class HardVSSoftAsseration

{
    @Test
    public void  testHardAsseration()
    {
        System.out.println("testing...");
        System.out.println("Automation testing");
        Assert.assertEquals(1, 1);

        System.out.println("testing...");
        System.out.println("Automation testing");
    }
}
