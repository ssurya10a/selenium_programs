package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultipleDataFromExcel {
	public static void main(String[] args) throws IOException {
		// Step 1: Convert the physical Excel file into a Java object
		FileInputStream fis = new FileInputStream("./src/test/resources/java.xlsx");

		// Step 2: Fetch the Workbook
		Workbook wb = WorkbookFactory.create(fis);

		// Step 3: Fetch the Sheet
		Sheet sh = wb.getSheet("Data");
		for (int i = 1; i <= sh.getLastRowNum(); i++) {
			for (int j = 0; j < sh.getRow(i).getLastCellNum(); j++) {
				String data = sh.getRow(i).getCell(j).toString();
				System.out.println(data + " ");
			}
			System.out.println("");
		}

	}
}