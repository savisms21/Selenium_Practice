package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Energy {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement br = driver.findElement(By.xpath("//a[text()='Brand Directory']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//scroll down
		js.executeScript("arguments[0].scrollIntoView(true)", br);
		//scroll up
		js.executeScript("arguments[0].scrollIntoView(false)", br);

	}

}
