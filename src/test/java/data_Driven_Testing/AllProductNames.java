package data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class AllProductNames {
	public static void main(String[] args) throws IOException {
		// Step 1: Convert the physical Excel file into a Java object
		FileInputStream fis = new FileInputStream("./src/test/resources/java.xlsx");

		// Step 2: Fetch the Workbook
		Workbook wb = WorkbookFactory.create(fis);

		// Step 3: Fetch the Sheet
		Sheet sh = wb.getSheet("data");

		// Step 4: Get the total number of rows (excluding header row)
		int rowCount = sh.getLastRowNum();

		System.out.println("Product Names:");
		// Step 5: Loop through each row starting from index 1 to skip header
		for (int i = 1; i <= rowCount; i++) {
			Row row = sh.getRow(i);
			org.apache.poi.ss.usermodel.Cell cell = row.getCell(0); // Get ProductName from column 0
			String productName = cell.getStringCellValue();
			System.out.println(productName);
		}

		// Step 6: Close the workbook
		wb.close();
	}
}