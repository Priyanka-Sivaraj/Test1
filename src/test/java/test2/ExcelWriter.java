package test2; 
import java.io.File; 
import java.io.FileOutputStream; 
import java.util.ArrayList; 
import java.util.List; 
import org.apache.poi.hssf.usermodel.HSSFWorkbook; 
import org.apache.poi.hssf.usermodel.HSSFSheet; 
import org.apache.poi.hssf.usermodel.HSSFCell; 
import org.apache.poi.hssf.usermodel.HSSFRow; 
public class ExcelWriter 
{ 
	public static void main (String[] args)throws Throwable 
	{ 
		File f = new File("/Users/priyankasivaraj/eclipse-workspace/Test1/EmployeeData.xls"); 
		FileOutputStream f1 = new FileOutputStream(f); 
		HSSFWorkbook book = new HSSFWorkbook(); 
		HSSFSheet sheet = book.createSheet("Test"); 
		HSSFRow row = sheet.createRow(0); 
		HSSFCell cell = row.createCell(0); 
		cell.setCellValue("Prika"); 
		List<String>p = new ArrayList(); 
		p.add("Priyanka"); 
		p.add("Sindhu"); 
		p.add("Anu"); 
		p.add("Jai"); 
		for(int i=0;i<p.size();i++) 
		{ 
			HSSFRow row1 = sheet.createRow(i+1); 
			HSSFCell cell1= row1.createCell(0); 
			cell1.setCellValue(p.get(i)); 
		} 
		book.write(f1); 
		System.out.println("Excel file created with data!");
	} 
}

