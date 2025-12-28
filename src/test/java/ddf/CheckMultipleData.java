package ddf;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class CheckMultipleData
{
    WebDriver driver;
    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        ChromeOptions options = new ChromeOptions();

        // Preferences map
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);  // Disables password save popup
        prefs.put("profile.password_manager_enabled", false);  // Disables password manager

        options.setExperimentalOption("prefs", prefs);

        // Optional: run in incognito mode to prevent stored password prompts
        options.addArguments("--incognito");

        // Optional: start maximized
        options.addArguments("start-maximized");

        // Launch browser
        driver = new ChromeDriver(options);
    }
    @Test
    public void checkMultipleData() throws IOException, InterruptedException {

        driver.get("https://www.saucedemo.com/");

        File excel = new File("C:\\Selenium\\ExcelFile.xlsx");

        FileInputStream objFile = new FileInputStream(excel);

        XSSFWorkbook wb = new XSSFWorkbook(objFile);

        XSSFSheet sheet = wb.getSheet("Data");

        int rowCount = sheet.getLastRowNum() + 1;

        int totalCell = sheet.getRow(0).getLastCellNum();

        for(int currentRow =1; currentRow < rowCount; currentRow++)
        {
            String userName = sheet.getRow(currentRow).getCell(0).toString();

            String passWord = sheet.getRow(currentRow).getCell(1).toString();

            System.out.println(userName);
            System.out.println(passWord);
            System.out.println("==========================================");

            driver.findElement(By.xpath("//input[@id=\"user-name\"]")).clear();
            driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys(userName);

            driver.findElement(By.xpath("//input[@id=\"password\"]")).clear();
            driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys(passWord);

            driver.findElement(By.xpath("//input[@id=\"login-button\"]")).click();
            Thread.sleep(2000);

            try
            {
                driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]")).click();
                Thread.sleep(2000);

                driver.findElement(By.xpath("//a[text()=\"Logout\"]")).click();
                Thread.sleep(2000);

                System.out.println("Login may have passed for :"+userName);
                sheet.getRow(currentRow).createCell(2).setCellValue("Passed");
            }
            catch (Exception e)
            {
                System.out.println("Login may have failed for :"+userName);
                sheet.getRow(currentRow).createCell(2).setCellValue("failed");
            }
        }
        FileOutputStream os = new FileOutputStream ("\"C:\\\\Selenium\\\\ExcelFile.xlsx\"");
        wb.write(os);
        wb.close();
    }
    @AfterMethod
    public void closeMethod()
    {
        //driver.close();
    }
}
