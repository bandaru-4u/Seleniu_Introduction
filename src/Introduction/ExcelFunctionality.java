package Introduction;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFunctionality {

	public ArrayList getData(String testcaseName) throws Exception
	{
		
	ArrayList<String> al = new ArrayList<String>();
File f = new File("D:\\Prasad\\Selenium 25.06\\Book1.xlsx");	

FileInputStream fis = new FileInputStream(f);
XSSFWorkbook workBook = new XSSFWorkbook(fis);
XSSFSheet sheet=workBook.getSheet("testdata");
Iterator<Row> row=sheet.iterator();
Row firstRow= row.next();
Iterator<Cell> cell=firstRow.iterator();

int column = 0;

while(cell.hasNext())
{
	int k=0;
	if(cell.next().getStringCellValue().equalsIgnoreCase("testcases"))
	{
		column = k;
	}
	k++;
}


while(row.hasNext())
{
	Row r=row.next();
	if(r.getCell(column).getStringCellValue().equalsIgnoreCase(testcaseName))
	{
		Iterator<Cell> cd=r.iterator();
			while(cd.hasNext())
			{
				Cell c1=cd.next();
				if(c1.getCellType()==CellType.STRING)
				{
					al.add(c1.getStringCellValue());
				}
				else
				{
					al.add(String.valueOf(c1.getNumericCellValue()));
				}
					
			}
		
	}
}

return al;
	}

}
