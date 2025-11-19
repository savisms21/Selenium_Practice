package com.hexa.test.login;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Sample_Actions {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.greenstechnologys.com/");
		driver.manage().window().maximize();
		
		
		WebElement course = driver.findElement(By.xpath("//a[text()='COURSES']"));
	   Actions action=new Actions(driver);
	   action.moveToElement(course).perform();
	   
	   WebElement oracle = driver.findElement(By.xpath("//span[text()='Oracle Training']"));
	    action.moveToElement(oracle).perform();
	    
		WebElement sql = driver.findElement(By.xpath("//span[text()='SQL Certification']"));
	action.moveToElement(sql).perform();
	sql.click();
	}

}
