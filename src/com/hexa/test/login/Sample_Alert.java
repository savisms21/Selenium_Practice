package com.hexa.test.login;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample_Alert {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		//WebElement button = driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		//button.click();
		//Alert alert = driver.switchTo().alert();
		//alert.accept();
		//WebElement btn = driver.findElement(By.xpath("(//a[@class='analystic'])[2]"));
		//btn.click();
		//WebElement btn1 = driver.findElement(By.xpath("//button[@class='btn btn-primary']"));
		//btn1.click();
		//Alert alert = driver.switchTo().alert();
		//alert.dismiss();
		
		WebElement e1 = driver.findElement(By.xpath("//a[text()='Alert with Textbox ']"));
		e1.click();
		WebElement e2 = driver.findElement(By.xpath("//button[@class='btn btn-info']"));
		e2.click();
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
		alert.sendKeys("Welcome to Demo Automation");
		alert.accept();
		
	}

}
