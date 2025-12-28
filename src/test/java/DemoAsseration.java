import org.testng.annotations.Test;

public class DemoAsseration
{
    @Test
    public void testTitle()
    {
        String exe_title="OpenCard";
        String act_title="OpenCard";

        if (exe_title.equals(act_title))
        {
            System.out.println("Test passed");
        }
        else
        {
            System.out.println("Test failed");
        }
    }
}
