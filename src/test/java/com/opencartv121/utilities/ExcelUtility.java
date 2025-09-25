package com.opencartv121.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	public FileInputStream fi;
	public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;
    public String filePath;

    public ExcelUtility(String filePath) {
        this.filePath=filePath;
    }

    public String getCellData(int rowNum, int colNum,String sheetName) throws IOException {
    	fi=new FileInputStream(filePath);
    	workbook=new XSSFWorkbook(fi);
    	sheet=workbook.getSheet(sheetName);
    	row= sheet.getRow(rowNum);
    	cell= row.getCell(colNum);
    	
    	DataFormatter formatter= new DataFormatter();
    	String data;
    	try {
    		data= formatter.formatCellValue(cell);
    	}
    	catch(Exception e) {
    		data=" ";
    	}
    	workbook.close();
    	fi.close();
    	return data;
    }

    public void setCellData(int rowNum, int colNum, String sheetName,String data) throws IOException {
        
    	File xlfile= new File(filePath);
    	if(!xlfile.exists()) {
    		workbook= new XSSFWorkbook();
    		fo=new FileOutputStream(filePath);
    		workbook.write(fo);
    		
    	}
    	
    	fi= new FileInputStream(filePath);
    	workbook= new XSSFWorkbook(fi);
    	if(workbook.getSheetIndex(sheetName)==-1) {
    		workbook.createSheet(sheetName);
    		
    	}
    	sheet=workbook.getSheet(sheetName);
    	
    	if(sheet.getRow(rowNum)==null) {
    		sheet.createRow(rowNum);
    	}
    	row=sheet.getRow(rowNum);
    	
    	cell=row.createCell(colNum);
    	cell.setCellValue(data);
    	fo= new FileOutputStream(filePath);
    	workbook.write(fo);
    	workbook.close();
    	fi.close();
    	fo.close();
    }

    public int getRowCount(String sheetName) throws IOException {
    	fi=new FileInputStream(filePath);
    	workbook=new XSSFWorkbook(fi);
    	sheet=workbook.getSheet(sheetName);
    	int rowCount=sheet.getLastRowNum();
    	workbook.close();
    	fi.close();
        return rowCount;
    }

    public int getCellCount(String sheetName,int rowNum) throws IOException {
    	fi=new FileInputStream(filePath);
    	workbook=new XSSFWorkbook(fi);
    	sheet=workbook.getSheet(sheetName);
    	row= sheet.getRow(rowNum);
    	int cellCount=row.getLastCellNum();
    	workbook.close();
    	fi.close();
        return cellCount;
        
    }

    public void closeWorkbook() {
        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

