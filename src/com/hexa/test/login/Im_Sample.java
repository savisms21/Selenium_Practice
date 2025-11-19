package com.hexa.test.login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Im_Sample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofDays(20));
		
		WebElement btn = driver.findElement(By.xpath("//a[text()='Create new account']"));
		btn.click();
		
		WebElement female = driver.findElement(By.xpath("//label[text()='Female']"));
		female.click();
		driver.quit();

	}

}
