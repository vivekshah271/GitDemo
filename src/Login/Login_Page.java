package Login;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.Scanner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.*;

public class Login {
	
	public static void ReadExcel(String excelFilePath,FileInputStream inputstream,XSSFWorkbook workbook,XSSFSheet sheet) throws IOException
	{
		List<String> username = new ArrayList();
		List<String> password = new ArrayList();
		int rows = sheet.getLastRowNum();
		int cols = sheet.getRow(1).getLastCellNum();
		System.out.println("Rows are "+rows+ " Columns are " +cols);
		Iterator iterator = sheet.iterator();
		for (int i = 1; i <= sheet.getLastRowNum(); i++) { // start from 1 to skip header row
		    XSSFRow row = sheet.getRow(i);
		    if (row != null) {
		        XSSFCell userCell = row.getCell(0); // column A (username)
		        XSSFCell passCell = row.getCell(1); // column B (password)

		        if (userCell != null) {
		            if (userCell.getCellType() == CellType.STRING) {
		                username.add(userCell.getStringCellValue());
		            } else if (userCell.getCellType() == CellType.NUMERIC) {
		                username.add(String.valueOf((long)userCell.getNumericCellValue()));
		            }
		        }

		        if (passCell != null) {
		            if (passCell.getCellType() == CellType.STRING) {
		                password.add(passCell.getStringCellValue());
		            } else if (passCell.getCellType() == CellType.NUMERIC) {
		                password.add(String.valueOf((long)passCell.getNumericCellValue()));
		            }
		        }
		    }
		}
		System.out.println(username + "    " +password);
		AutomateLogin(username,password);
	}
	
	public static void AutomateLogin(List username,List Password) {
		WebDriver driver  = new ChromeDriver();
	}
	

	public static void main(String[] args) throws  IOException {
		
		//Used to Read data From Excel 
		String excelFilePath = ".\\datafiles\\logincase.xlsx";
		FileInputStream inputstream = new FileInputStream(excelFilePath);
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheetAt(0);
		ReadExcel(excelFilePath,inputstream,workbook,sheet);

	    
	}
}
