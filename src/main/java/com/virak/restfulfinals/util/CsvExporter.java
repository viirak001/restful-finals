package com.virak.restfulfinals.util;

import com.virak.restfulfinals.modelEntity.Employee;
import org.apache.commons.io.output.ByteArrayOutputStream;

import java.io.PrintWriter;
import java.util.List;

public class CsvExporter {
    public static byte[] export(List<Employee> employees) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        // Header
        writer.println("ID,First Name,Last Name,Email,Position,Status,Department");

        for (Employee e : employees) {
            writer.println(
                    e.getId() + "," +
                            e.getFirstName() + "," +
                            e.getLastName() + "," +
                            e.getEmail() + "," +
                            e.getPosition() + "," +
                            e.getStatus() + "," +
                            (e.getDepartment() != null ? e.getDepartment().getName() : "")
            );
        }

        writer.flush();
        return out.toByteArray();
    }
}
