package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("greenstechno");
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("greens123");
		WebElement login = driver.findElement(By.name("login"));
		login.click();
		
		
	}

}
