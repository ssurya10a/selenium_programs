package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteBackDataToExcel {
	public static void main(String[] args) throws IOException {

		// Convert the physical Excel file into a Java object
		FileInputStream fis = new FileInputStream("E:\\selenium\\java.xlsx");

		// Fetch the Workbook
		Workbook wb = WorkbookFactory.create(fis);

		// Fetch the Sheet
		Sheet sh = wb.getSheet("Data");

		// fetch the row
		Row r = sh.getRow(2);

		// create a cell in existing row row
		Cell c = r.createCell(4);

		// set some value in the cell
		c.setCellValue("surya");

		// create new row
		Row R = sh.createRow(6);

		// create new cell
		Cell C = R.createCell(4);

		// add some vale to that cell
		C.setCellValue("surya surya");

		// Convert the java object file to physical Excel file
		FileOutputStream fos = new FileOutputStream("E:\\selenium\\java.xlsx");

		// Write the output in workbook
		wb.write(fos);

		// Close the workbook
		wb.close();
	}
}
