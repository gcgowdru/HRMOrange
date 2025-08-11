package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*; 

public class ExcelWriter {

    public static String writeLoginData() throws IOException {
        File file = new File("src/test/resources/testdata/LoginData2.xlsx");

        if (file.exists()) {
            System.out.println("⚠️ Excel file already exists at: " + file.getAbsolutePath());
            return file.getAbsolutePath();
        }

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Login");

        Object[][] data = {
            {"Username", "Password", "res"},
            {"Admin", "admin123", "Valid"},
            {"pooja", "wrongpass1", "Invalid"},
            {"wrong1", "admin123", "Invalid"},
            {"testuser", "testpass", "Invalid"},
            {"admin", "12fdd344", "Invalid"}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i);
            for (int j = 0; j < data[i].length; j++) {
                row.createCell(j).setCellValue((String) data[i][j]);
            }
        }

        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        workbook.close();
        fos.close();

        String absolutePath = file.getAbsolutePath();
        System.out.println("✅ Excel file created at: " + absolutePath);
        return absolutePath;
    }
}
