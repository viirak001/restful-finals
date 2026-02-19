package com.virak.restfulfinals.util;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.virak.restfulfinals.modelEntity.Employee;

import java.io.ByteArrayOutputStream;
import java.util.List;

public class PdfExporter {
    public static byte[] export(List<Employee> employees) {

        try {
            Document document = new Document();
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("Employee Report"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(7);

            table.addCell("ID");
            table.addCell("First Name");
            table.addCell("Last Name");
            table.addCell("Email");
            table.addCell("Position");
            table.addCell("Status");
            table.addCell("Department");

            for (Employee e : employees) {
                table.addCell(String.valueOf(e.getId()));
                table.addCell(e.getFirstName());
                table.addCell(e.getLastName());
                table.addCell(e.getEmail());
                table.addCell(e.getPosition());
                table.addCell(e.getStatus());
                table.addCell(
                        e.getDepartment() != null ?
                                e.getDepartment().getName() : ""
                );
            }

            document.add(table);
            document.close();

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("PDF export failed", e);
        }
    }
}
