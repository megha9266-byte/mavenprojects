package maven_123;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

public class framework {

	
		static WebDriver driver;
		static List<String> usernamelist=new ArrayList<String>();
		static List<String> pwdlist=new ArrayList<String>();
		@Test
		public static void readexcel() throws IOException  
	    {
			//excel
			FileInputStream file=new FileInputStream("\"C:\\Users\\msharma6\\OneDrive - Infor\\Desktop\\datadrivenframwwork.txt.zmdownload\"");
			//workbook--workbook is presnt in the file object
			XSSFWorkbook workbook=new XSSFWorkbook(file);
			//to get the sheet from the work book
			XSSFSheet sheet=workbook.getSheet("Sheet1");//providing sheet name
			//XSSFSheet sheet=workbook.getSheetAt(0);//providing index for the sheets present
			
			//no.of rows
			int rowcnt=sheet.getLastRowNum();
			System.out.println(rowcnt);
			
			//to focus on row inorder to get the column numbers
			int colcnt=sheet.getRow(0).getLastCellNum();
			System.out.println(colcnt);
			
			//to read the values from excel sheet
			for (int i=0;i<=rowcnt;i++){
				XSSFRow currentrow=sheet.getRow(i);
				//to read the cell values from the current row the below for loop is given
				for(int j=0;j<colcnt;j++){

					if(j%2==0) {

						String username=currentrow.getCell(j).toString();
						//String cellvalue=currentrow.getCell(j).
						System.out.println("   "+username);
						usernamelist.add(username);
					}
						else {
							String password=currentrow.getCell(j).toString();
							//String cellvalue=currentrow.getCell(j).
							System.out.println("   "+password);
							
							pwdlist.add(password);
						}
					
				
				
				}
				System.out.println();
				System.out.println("username:"+usernamelist);
				System.out.println("password:"+pwdlist);
			}
			
			
			workbook.close();
			
	    }}