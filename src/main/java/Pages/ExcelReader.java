package Pages;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
public class ExcelReader 

{
	 public static Object[][] getExcelData(String filePath, String sheetName) 
	 
	{                                                                                                                                          
	         Object[][] data = null;
	         try {
	        	
	            FileInputStream file = new FileInputStream(filePath);    
	            Workbook workbook = new XSSFWorkbook(file);
	            Sheet sheet = workbook.getSheet(sheetName);
	            int rowCount = sheet.getPhysicalNumberOfRows();
	            int colCount = sheet.getRow(0).getLastCellNum();
 
	            data = new Object[rowCount - 1][colCount];  
	            
 
	            for (int i = 1; i < rowCount; i++) {                                                                       
	                Row row = sheet.getRow(i);
	                for (int j = 0; j < colCount; j++) {                                  
	                    Cell cell = row.getCell(j);  
	                    data[i - 1][j] = cell.toString(); 
	                }                                                                                                                                                                                                                                                                        
	            }    
	            workbook.close();
	            file.close();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return data;
	    }
	}