package Introduction;

import java.io.File;
import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExcelDataProvider {

@Test(dataProvider="driveTest")
public void testcaseData(String Greeting, String Communication, String id)
{
System.out.println(Greeting+Communication+id);	
}


@DataProvider(name="driveTest")
public Object[][] getData() throws Exception
{
	FileInputStream fis = new FileInputStream(new File("D:\\\\Prasad\\\\Selenium 25.06\\\\Book2.xlsx"));
	XSSFWorkbook workBook= new XSSFWorkbook(fis);
	XSSFSheet sheet=	workBook.getSheetAt(0);
int noOfRows = sheet.getPhysicalNumberOfRows();
XSSFRow row=sheet.getRow(0);
int noOfColumns =row.getPhysicalNumberOfCells();
DataFormatter formatter=  new DataFormatter();
	Object[][] obj =  new Object[noOfRows-1][noOfColumns];
	
	for(int i=0;i<noOfRows-1;i++)
	{
		row=sheet.getRow(i+1);
		for(int j=0;j<noOfColumns;j++)
		{
		XSSFCell cell=row.getCell(j);
		obj[i][j] = formatter.formatCellValue(cell);
				//cell.getStringCellValue();
		}
	}
	
	return obj;
}

}
