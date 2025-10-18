package com.testcomponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
//import irctc.pageobjects.Landingpage;


public class BaseTest<Landingpage> {
	
	public WebDriver driver;
	public Landingpage lpx;


public WebDriver initializeDriver() throws IOException
{
	
	
Properties prop=new Properties();
FileInputStream fis=new FileInputStream(System.getProperty("user.dir")
					+ "//src//main//java//com//resources//GlobalData.properties");
 	prop.load(fis);
	String browserName = prop.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
	//prop.getProperty("browser");

String browserName1 = prop.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");

if (browserName1 != null && browserName1.contains("chrome")) {
    // Initialize Chrome driver


	
	if (browserName1.contains("chrome")) {
		ChromeOptions options = new ChromeOptions();
		WebDriverManager.chromedriver().setup();
		if(browserName1.contains("headless")){
		options.addArguments("headless");
		}		
		driver = new ChromeDriver(options);
		driver.manage().window().setSize(new Dimension(1440,900));//full screen

	} else if (browserName1.equalsIgnoreCase("firefox")) {
		System.setProperty("webdriver.gecko.driver",
				"//Users//rp62040//Downloads//geckodriver-v0.36.0-win-aarch64");
		driver = new FirefoxDriver();
		// Firefox
	} else if (browserName1.equalsIgnoreCase("edge")) {
		// Edge
		System.setProperty("webdriver.edge.driver", "edge.exe");
		driver = new EdgeDriver();
	}

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	return driver;
}
return driver;}

public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
{
	TakesScreenshot ts = (TakesScreenshot)driver;
	File source = ts.getScreenshotAs(OutputType.FILE);
	File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
	FileUtils.copyFile(source, file);
	return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	
	
}
}
	

