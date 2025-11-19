package com.hexa.test.login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Company_Web {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		WebElement table = driver.findElement(By.id("customers"));
		
		List<WebElement> tablerow = table.findElements(By.tagName("tr"));
		
		for (int i = 0; i < tablerow.size(); i++) {
			WebElement element = tablerow.get(i);
			String text = element.getText();
			System.out.println(text);
		}
	}

}
