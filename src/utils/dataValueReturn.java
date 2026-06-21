package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dataValueReturn {
	public static String getcellData(String filePath,String sheetName,int rownum, int colNum)
	{
		String result = "";
		try {
			FileInputStream fls = new FileInputStream(filePath);
			Workbook wb = null;
			try {
				wb = new XSSFWorkbook(fls);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			Sheet s=wb.getSheet(sheetName);
			Row row=s.getRow(rownum);
			Cell cell=row.getCell(colNum);
			result=cell.toString();	
			
	
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;

	}
}
