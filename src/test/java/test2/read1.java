package test2;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
public class read1 
{
    public static void main(String[] args) throws Throwable 
    {
        // 🔹 Step 1: Create file reference
        File f = new File("/Users/priyankasivaraj/eclipse-workspace/Test1/target/book1.xls");
        FileOutputStream f1 = new FileOutputStream(f);
        // 🔹 Step 2: Create workbook and sheet
        HSSFWorkbook book = new HSSFWorkbook();
        HSSFSheet sheet = book.createSheet("Diagonal Data");
        // 🔹 Step 3: Prepare data
        List<String> p = new ArrayList<>();
        p.add("Priyanka");
        p.add("Sindhu");
        p.add("Anu");
        p.add("Jai");
        p.add("Renu");
        p.add("Deepu");
        // 🔹 Step 4: Write each item to row n, column n
        for (int i = 0; i < p.size(); i++) 
        {
            HSSFRow row = sheet.createRow(i); // Row index i = Row n
            HSSFCell cell = row.createCell(i); // Column index i = Column n
            cell.setCellValue(p.get(i)); // Set value
        }
        // 🔹 Step 5: Save workbook
        book.write(f1);
        f1.close();
        book.close();
        System.out.println("Excel file created with diagonal data!");
    }
}
