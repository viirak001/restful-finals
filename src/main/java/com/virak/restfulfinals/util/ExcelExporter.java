package com.virak.restfulfinals.util;

import com.virak.restfulfinals.modelEntity.Employee;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.util.List;

public class ExcelExporter {
    public static byte[] export(List<Employee> employees) {

        try (Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet("Employees");

            Row headerRow = sheet.createRow(0);
            String[] columns = {
                    "ID", "First Name", "Last Name",
                    "Email", "Position", "Status", "Department"
            };

            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
            }

            int rowIdx = 1;

            for (Employee e : employees) {
                Row row = sheet.createRow(rowIdx++);

                row.createCell(0).setCellValue(e.getId());
                row.createCell(1).setCellValue(e.getFirstName());
                row.createCell(2).setCellValue(e.getLastName());
                row.createCell(3).setCellValue(e.getEmail());
                row.createCell(4).setCellValue(e.getPosition());
                row.createCell(5).setCellValue(e.getStatus());
                row.createCell(6).setCellValue(
                        e.getDepartment() != null ?
                                e.getDepartment().getName() : ""
                );
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Excel export failed", e);
        }
    }
}
