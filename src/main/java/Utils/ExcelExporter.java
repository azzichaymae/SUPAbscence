package Utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import Model.Absence;
import Model.EtudiantDB;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelExporter {

    public void exportToExcel(List<Absence> absences, String filePath) {
        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Absences");

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Etudiant");
        headerRow.createCell(1).setCellValue("Module");
        headerRow.createCell(2).setCellValue("Date");
       
        // Populate the rows with data
        int rowCount = 1;
        for (Absence absence : absences) {
            Row row = sheet.createRow(rowCount++);
            row.createCell(0).setCellValue(EtudiantDB.getFullName(absence.getEtudiant()));
            row.createCell(1).setCellValue(absence.getModule());
            row.createCell(2).setCellValue(absence.getDate().toString());
        }

        for (int i = 0; i < 3; i++) {
            sheet.autoSizeColumn(i);
        }

        
        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
        } catch (IOException e) {
            System.err.println("Error writing to Excel file: " + e.getMessage());
        } finally {
            try {
                workbook.close();
                
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
