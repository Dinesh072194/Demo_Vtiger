package practice2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FromExcelFile {
	/**
	 * 
	 * @param sheetname
	 * @param row
	 * @param col
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	
	public String toreadDatafromExcelFile(String sheetname,int row,int col) throws EncryptedDocumentException, IOException{
		
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\testData1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String value = wb.getSheet("Contacts").getRow(row).getCell(col).toString();
		return value;
	}
	
}
