package com.empresa.crudmixto.service;

import com.empresa.crudmixto.entity.Empleado;
import com.empresa.crudmixto.entity.Proyecto;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExportService {

    public byte[] exportEmpleadosToExcel(List<Empleado> empleados) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Empleados");

        // Crear estilos
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);

        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);

        // Crear fila de encabezado
        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Nombre", "Cargo", "Salario", "Email"};

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Crear filas de datos
        int rowNum = 1;
        for (Empleado empleado : empleados) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(empleado.getId());
            row.createCell(1).setCellValue(empleado.getNombre());
            row.createCell(2).setCellValue(empleado.getCargo());
            row.createCell(3).setCellValue(empleado.getSalario().doubleValue());
            row.createCell(4).setCellValue(empleado.getEmail());

            // Aplicar estilo a las celdas de datos
            for (int i = 0; i < 5; i++) {
                row.getCell(i).setCellStyle(dataStyle);
            }
        }

        // Autoajustar columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream.toByteArray();
    }

    public byte[] exportEmpleadosToPDF(List<Empleado> empleados) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(outputStream);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Título
        Paragraph title = new Paragraph("Lista de Empleados")
                .setTextAlignment(TextAlignment.CENTER)
                .setFontSize(20);
        document.add(title);
        document.add(new Paragraph("\n"));

        // Crear tabla
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2, 2, 1, 2}))
                .useAllAvailableWidth();

        // Encabezados
        table.addHeaderCell("ID");
        table.addHeaderCell("Nombre");
        table.addHeaderCell("Cargo");
        table.addHeaderCell("Salario");
        table.addHeaderCell("Email");

        // Datos
        for (Empleado empleado : empleados) {
            table.addCell(String.valueOf(empleado.getId()));
            table.addCell(empleado.getNombre());
            table.addCell(empleado.getCargo());
            table.addCell(empleado.getSalario().toString());
            table.addCell(empleado.getEmail());
        }

        document.add(table);
        document.close();

        return outputStream.toByteArray();
    }

    public byte[] exportProyectosToExcel(List<Proyecto> proyectos) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Proyectos");

        // Crear estilos
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);

        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);

        // Crear fila de encabezado
        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Nombre", "Descripción", "Empleado ID", "Estado"};

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Crear filas de datos
        int rowNum = 1;
        for (Proyecto proyecto : proyectos) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(proyecto.getId());
            row.createCell(1).setCellValue(proyecto.getNombre());
            row.createCell(2).setCellValue(proyecto.getDescripcion());
            row.createCell(3).setCellValue(proyecto.getEmpleadoId());
            row.createCell(4).setCellValue(proyecto.getEstado());

            // Aplicar estilo a las celdas de datos
            for (int i = 0; i < 5; i++) {
                row.getCell(i).setCellStyle(dataStyle);
            }
        }

        // Autoajustar columnas
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream.toByteArray();
    }

    public byte[] exportProyectosToPDF(List<Proyecto> proyectos) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(outputStream);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Título
        Paragraph title = new Paragraph("Lista de Proyectos")
                .setTextAlignment(TextAlignment.CENTER)
                .setFontSize(20);
        document.add(title);
        document.add(new Paragraph("\n"));

        // Crear tabla
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 2, 3, 1, 1}))
                .useAllAvailableWidth();

        // Encabezados
        table.addHeaderCell("ID");
        table.addHeaderCell("Nombre");
        table.addHeaderCell("Descripción");
        table.addHeaderCell("Empleado ID");
        table.addHeaderCell("Estado");

        // Datos
        for (Proyecto proyecto : proyectos) {
            table.addCell(proyecto.getId());
            table.addCell(proyecto.getNombre());
            table.addCell(proyecto.getDescripcion());
            table.addCell(proyecto.getEmpleadoId());
            table.addCell(proyecto.getEstado());
        }

        document.add(table);
        document.close();

        return outputStream.toByteArray();
    }
}