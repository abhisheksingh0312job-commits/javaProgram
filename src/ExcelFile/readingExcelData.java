package ExcelFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readingExcelData {
	public static String filePath="resources/text_data.xlsx"; 
	public static FileInputStream file;

	public static void main(String[] args) {
		// TODO Auto-generated method stubS
	 
		try {
			file=new FileInputStream(filePath);
			Workbook wb;
			try {
				wb = new XSSFWorkbook(file);
				Sheet s=wb.getSheet("Employee Data");
				int rowCount=s.getPhysicalNumberOfRows();

				
				System.out.println(rowCount);
				for(int r=0;r<rowCount;r++)
				{
					Row row =s.getRow(r);
					int colCount=row.getPhysicalNumberOfCells();
					for(int c=0;c<colCount;c++)
					{
						//Cell cell=row.getCell(c)
						Cell cell=row.getCell(1); //getting the specific cell value
						System.out.println(cell.toString()+" ");
					}
					System.out.println();
				}
				wb.close();
				file.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		

	}

}
