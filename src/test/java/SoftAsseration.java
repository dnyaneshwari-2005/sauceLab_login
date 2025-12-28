import org.testng.Assert;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsseration

{
    @Test
    public void  softAsseration()
    {
        System.out.println("testing...");
        System.out.println(" Soft Automation testing");


        SoftAssert sa= new SoftAssert();
        sa.assertEquals("profile","homepage");

        System.out.println("testing...");
        System.out.println("Automation testing");

        sa.assertAll(); //mandatory
    }
}
