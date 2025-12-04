package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToReadDataFromMultipleSheets {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Mobile");
		
		int rowCount=sh.getLastRowNum();
		for(int i=1;i<=rowCount;i++)
		{
		String ProductCategory = sh.getRow(i).getCell(0).getStringCellValue();
		String ProductName = sh.getRow(i).getCell(1).getStringCellValue();
		
		System.out.println(ProductCategory+"=="+ProductName);
	}

	}
}
