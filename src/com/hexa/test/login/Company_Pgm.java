package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Company_Pgm {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement uname = driver.findElement(By.id("email"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','greens@123')", uname);
		WebElement pwd = driver.findElement(By.id("pass"));
		js.executeScript("arguments[0].setAttribute('value','abcd123')", pwd);
		WebElement login = driver.findElement(By.name("login"));
		login.click();
		
		
		

	}

}
