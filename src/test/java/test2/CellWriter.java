package test2;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
public class CellWriter 
{
    public static void main(String[] args) throws Throwable 
    {
        // 🔹 Step 1: Create file reference
        File f = new File("/Users/priyankasivaraj/eclipse-workspace/Test1/SpecificCells.xls");
        FileOutputStream f1 = new FileOutputStream(f);
        // 🔹 Step 2: Create workbook and sheet
        HSSFWorkbook book = new HSSFWorkbook();
        HSSFSheet sheet = book.createSheet("Spaced Diagonal");
        // 🔹 Step 3: Prepare data
        List<String> p = new ArrayList<>();
        p.add("Priyanka");
        p.add("Sindhu");
        p.add("Anu");
        p.add("Jai");
        p.add("Renu");
        p.add("Deepu");

        // 🔹 Step 4: Write each item to Row (2*i), Column (2*i)
        for (int i = 0; i < p.size(); i++) {
            int rowIndex = i * 2;      // 0, 2, 4, 6, 8, 10 → Row 1, 3, 5, 7, 9, 11
            int colIndex = i * 2;      // Same for columns → Column 1, 3, 5, 7, 9, 11

            HSSFRow row = sheet.createRow(rowIndex);
            HSSFCell cell = row.createCell(colIndex);
            cell.setCellValue(p.get(i));
        }

        // 🔹 Step 5: Save workbook
        book.write(f1);
        f1.close();
        book.close();

        System.out.println("Excel file created with spaced diagonal data!");
    }
}
