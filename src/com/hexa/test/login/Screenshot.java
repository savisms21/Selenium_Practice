package com.hexa.test.login;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.facebook.com/");
	    driver.manage().window().maximize();
	    Thread.sleep(2000);
	    
	    TakesScreenshot tc=(TakesScreenshot)driver;
	    File srcFile=tc.getScreenshotAs(OutputType.FILE);
	    File destFile=new File("C:\\Users\\SAVITHA\\eclipse-workspace\\Project_Selenium\\img.png");
	    FileUtils.copyFile(srcFile, destFile);
	    

	}

}
