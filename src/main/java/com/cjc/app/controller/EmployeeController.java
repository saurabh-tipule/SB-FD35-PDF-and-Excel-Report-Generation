package com.cjc.app.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Employee;
import com.cjc.app.report.ExcelGenerator;
import com.cjc.app.report.PdfGenerator;
import com.cjc.app.service.EmployeeService;
import com.lowagie.text.DocumentException;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService employeeservice;

	@Autowired
	private PdfGenerator PdfGenerator;
	
	@Autowired
	private ExcelGenerator excelGenerator;

	@GetMapping(value = "/generate-pdf")
	public void generatePdfReport(HttpServletResponse response) throws DocumentException, IOException {

		response.setContentType("application/pdf");

		String headerKey = "Content-Disposition";
		String headerValue = "attachment; filename=EmployeeReport.pdf";

		response.setHeader(headerKey, headerValue);

		// Fecth All Data of Employee from

		List<Employee> emplist = employeeservice.getAllEmployee();
		PdfGenerator.generatePdf(emplist, response);
	}
	
	
	@GetMapping(value = "/generate-excel")
	public void generateExcelReport(HttpServletResponse response) throws DocumentException, IOException {

		response.setContentType("application/octet-stream");

		String headerKey = "Content-Disposition";
		String headerValue = "attachment; filename=EmployeeReport.xls";
		response.setHeader(headerKey, headerValue);
		

		List<Employee> emplist = employeeservice.getAllEmployee();
		
		excelGenerator.generateExcel(emplist, response);
		
	}

}
