package com.opencartv121.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException{
		String path=".//testData\\TestData.xlsx";
		
		ExcelUtility xlUtility= new ExcelUtility(path);
		
		int totalrows=xlUtility.getRowCount("Sheet1");
		int totalCols=xlUtility.getCellCount("Sheet1", 1);
		
		String loginData[][]=new String[totalrows][totalCols];
		
		for(int i=1;i<=totalrows;i++) {
			for(int j=0;j<totalCols;j++) {
				loginData[i-1][j]=xlUtility.getCellData(i, j, "sheet1");
			}
		}
		return loginData;
		
	}
}
