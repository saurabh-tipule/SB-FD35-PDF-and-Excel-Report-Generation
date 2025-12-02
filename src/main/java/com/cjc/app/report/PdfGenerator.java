package com.cjc.app.report;

import java.awt.Color;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;

import com.cjc.app.model.Employee;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Component
public class PdfGenerator {

	public void generatePdf(List<Employee> emList, HttpServletResponse servletResponse)
			throws DocumentException, IOException {

		// Write PDF generation Logic

		Document document = new Document();

		PdfWriter pdfWriter = PdfWriter.getInstance(document, servletResponse.getOutputStream());

		document.open();

		Font font = new Font(Font.HELVETICA, 14, Font.BOLDITALIC, Color.black);

		// Add Company Logo in Document

		Image img = Image.getInstance("D:/CJC/CJC.png");
		img.scalePercent(50, 50);
		img.setAlignment(Element.ALIGN_CENTER);
		document.add(img);

		
		//Add Paragraph In Document
		Paragraph para = new Paragraph("EMPLOYEE REPORT", font);

		document.add(para);

		List<String> columnNames = Arrays.asList("Employee ID","Employee Department","Employee Name","Employee Salary");
		
		
		PdfPTable table = new PdfPTable(4);

		for(int i=0; i<4; i++) {
			PdfPCell cell = new PdfPCell(new Phrase(columnNames.get(i)));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBackgroundColor(Color.CYAN);
			table.addCell(cell);
		}
		
		
		for (Employee emp : emList) {
			table.addCell(String.valueOf(emp.getEmpId()));
			table.addCell(emp.getEmpDept());
			table.addCell(emp.getEmpName());
			table.addCell(String.valueOf(emp.getEmpSal()));

		}

		document.add(table);
		document.close();
		pdfWriter.close();

	}

}
