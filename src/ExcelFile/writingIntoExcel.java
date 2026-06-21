package ExcelFile;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writingIntoExcel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Workbook wb=new XSSFWorkbook();
		Sheet s=wb.createSheet("Employee Data");
		Object[][] data= {
				{"Sno","Name","Age","Salary"},
				{1,"Abhishek Singh",12,38768},
				{2,"Sarukh",34,343255},
				{1,"Sanvi",3,15000},
				{2,"Javed",80,343255},
				{1,"Deepak",21,6575675},
				{2,"Anjai",19,9679769},
				
		};
		int rowCount=0;
		for(Object[] rowdata:data )
		{
			Row row=s.createRow(rowCount++);
			int colCount=0;
			for(Object field:rowdata)
			{
				Cell cell=row.createCell(colCount++);
				if( field instanceof String)
				{
					cell.setCellValue((String) field);
				}
				else if( field instanceof Integer)
				{
					cell.setCellValue((Integer) field);
				}
				else if( field instanceof Double)
				{
					cell.setCellValue((Double) field);
				}
			}

		}
		//Auto Size Column
		for(int i=0;i<data[0].length;i++)
		{
			s.autoSizeColumn(i);
			
		}
		//Writing to file
		try {
			FileOutputStream fos=new FileOutputStream("resources/text_data.xlsx");
			try {
				wb.write(fos);
				fos.close();
				wb.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		System.out.println("File is successfully created and data uploaded");
		

	}

}
