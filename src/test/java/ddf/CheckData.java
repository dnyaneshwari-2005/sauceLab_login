package ddf;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

public class CheckData
{
    WebDriver driver;

    @BeforeMethod
    public void setup()
    {
        driver = new ChromeDriver();
    }

    @Test
    public void democheck() throws IOException
    {
        driver.get("https://www.saucedemo.com/");

        //create a object of file class to open excel file

        File excel = new File("C:\\Selenium\\ExcelFileTest.xlsx");

           //create a object of fileInputStream

        FileInputStream objFile = new FileInputStream(excel);

          // workbook--> sheet--> row--> cells
          //create a object of XSSFWorkbook <--these class to handle file

        XSSFWorkbook wb = new XSSFWorkbook(objFile);

          //create a  object of sheet

        XSSFSheet sheet = wb.getSheetAt(0);

            // XSSFSheet sh= wb.getSheet("ReadData");
            //create a object of row
           //total row count in sheet

        int rowCount = sheet.getLastRowNum()+1;

            //for cells
            //get total cell count in row

        int totalCell = sheet.getRow(0).getLastCellNum();

             //Nested for loop
             //create a outer for loop for row

        for (int currentRow = 0; currentRow < rowCount; currentRow++)
        {
              //create a inner for loop for column / cell
            for (int currentcell = 0; currentcell < totalCell; currentcell++)
            {
                 // print the cell data
                System.out.print(sheet.getRow(currentRow).getCell(currentcell).toString());
                System.out.print("\t");
            }
            System.out.println();
        }
        wb.close();
    }

    @AfterMethod
    public void closemethod()
    {
       // driver.quit();
    }
}



