package com.cjc.app.report;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.stereotype.Component;

import com.cjc.app.model.Employee;

@Component
public class ExcelGenerator {

	
	public void generateExcel(List<Employee> emplist, HttpServletResponse response) throws IOException
	{
		HSSFWorkbook workbook = new HSSFWorkbook();
		
		HSSFSheet sheet = workbook.createSheet("Emplopyee Report");
		
		HSSFRow hssfRow = sheet.createRow(0);
		
		hssfRow.createCell(0).setCellValue("Employee ID");
		hssfRow.createCell(1).setCellValue("Employee Department");
		hssfRow.createCell(2).setCellValue("Employee Name");
		hssfRow.createCell(3).setCellValue("Employee Salary");
		
		int i= 1;
		
		for( Employee emp   : emplist)
		{
			HSSFRow datarow = sheet.createRow(i);
			
			datarow.createCell(0).setCellValue(emp.getEmpId());
			datarow.createCell(1).setCellValue(emp.getEmpDept());
			datarow.createCell(2).setCellValue(emp.getEmpName());
			datarow.createCell(3).setCellValue(emp.getEmpSal());
			i++;
		}
		
		workbook.write(response.getOutputStream());
		workbook.close();
		
	}
	
}
