package com.opencartv121.testbase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;



public class BaseClass {

	public static WebDriver driver;
	public Logger log= LogManager.getLogger(this.getClass());
	public Properties properties;

	@BeforeClass(groups= {"sanity","regression","master"})
	@Parameters({"browser","os"})
	public void setUp(String br,String os) throws IOException {
		
		FileInputStream file = new FileInputStream("./src\\test\\resources\\config.properties");
		properties= new Properties();
		properties.load(file);
		
		if(properties.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities desiredCapabilities= new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows")) {
				desiredCapabilities.setPlatform(Platform.WINDOWS);
			}
			else if(os.equalsIgnoreCase("mac")) {
				desiredCapabilities.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("linux")) {
				desiredCapabilities.setPlatform(Platform.LINUX);
			}
			else {
				log.info("No os found");
				return;
			}
			
			switch(br.toLowerCase()) {
			case "chrome": desiredCapabilities.setBrowserName("chrome"); break;
			case "edge": desiredCapabilities.setBrowserName("MicrosoftEdge");break;
			case "firefox":desiredCapabilities.setBrowserName("firefox");break;
			default : System.out.println("Driver is not found!!!"); return;
			}
			
			driver= new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),desiredCapabilities);
		}
		
		if(properties.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			switch(br.toLowerCase()) {
			case "chrome": driver = new ChromeDriver(); break;
			case "edge": driver= new EdgeDriver();break;
			case "firefox":driver= new FirefoxDriver();break;
			default : System.out.println("Driver is not found!!!"); return;
			}
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().deleteAllCookies();
		driver.navigate().to(properties.getProperty("appURL"));
		driver.manage().window().maximize();
		
	}
	
	@AfterClass(groups= {"sanity","regression","master"})
	public void tearDown() {
		driver.quit();
	}
	
	public String randomString() {
		String str=RandomStringUtils.randomAlphabetic(3, 8);
		return str;
		
	}
	
	public String randomNumber() {
		String num=RandomStringUtils.randomNumeric(10, 10);
		return num;
	}
	
	public String randomAlpha() {
		 String num=RandomStringUtils.randomAlphanumeric(6);
		 return num;
	}

	public String captureScreen(String tname) throws IOException {
		// TODO Auto-generated method stub
		String timeStamp=new SimpleDateFormat("yyyMMddhhmmss").format(new Date());
		
		TakesScreenshot sc = (TakesScreenshot) driver;
		File src = sc.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath= System.getProperty("user.dir")+"//screenshot//"+tname+"-"+ timeStamp +".png";
		File des = new File(targetFilePath);
//		src.renameTo(des);
		
			FileUtils.copyFile(src, des);
		
		return targetFilePath;
	}
}
