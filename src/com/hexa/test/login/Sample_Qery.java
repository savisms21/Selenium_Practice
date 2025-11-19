package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample_Qery {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement create = driver.findElement(By.xpath("(//a[@role='button'])[2]"));
		create.click();
		Thread.sleep(3000);
		
		WebElement day = driver.findElement(By.id("day"));
		Select s=new Select(day);
		s.selectByVisibleText("10");
		
		
		WebElement month = driver.findElement(By.id("month"));
		Select s1=new Select(month);	
		s1.selectByValue("5");
		
		
		WebElement year = driver.findElement(By.id("year"));
		Select s2=new Select(year);
		s2.selectByIndex(5);
	}

}
