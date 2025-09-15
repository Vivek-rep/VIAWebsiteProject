import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;


public class excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		FileInputStream inputstream = new FileInputStream(".\\target\\VIA.xlsx");

        // 2. Create Workbook
        Workbook workbook = WorkbookFactory.create(inputstream);

        // 3. Get sheet
        Sheet sheet = workbook.getSheet("Logindata");

        // 4. Get row count
        int rowCount = sheet.getLastRowNum();   // last row index
        // Get column count from first row (header)
        int colCount = sheet.getRow(0).getLastCellNum();

        
        System.out.println("Row count value from the sheet is : = "+rowCount);
        System.out.println("Column count value from the sheet is : = "+colCount);
        
        
        // 5. Loop through rows
        for (int i = 0; i <= rowCount; i++) {
            Row row = sheet.getRow(i);
            
            
            
                 // 6. Loop through columns
            for (int j = 0; j < colCount; j++) {
                Cell cell = row.getCell(j);
                
                if(cell==null)
                {
             	   System.out.print("Blank Cell \t");
                }
                else
                {
                
               System.out.print(cell.getStringCellValue()+ "\t");
              
                }
               
                }
            System.out.println();
            }
            
        

        // 7. Close resources
        workbook.close();
        inputstream.close();
    }
}