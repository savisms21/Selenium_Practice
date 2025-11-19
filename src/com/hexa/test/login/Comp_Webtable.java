package com.hexa.test.login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Comp_Webtable {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		WebElement table = driver.findElement(By.id("customers"));
		
		List<WebElement> tablerow = table.findElements(By.tagName("tr"));
		
		for (int i = 0; i < tablerow.size(); i++) {
			WebElement element = tablerow.get(i);
			
			//List<WebElement> tableheading = element.findElements(By.tagName("th"));
			List<WebElement> tableheading = element.findElements(By.tagName("td"));
			
			for (int j = 0; j < tableheading.size(); j++) {
				WebElement e1 = tableheading.get(j);
				String text = e1.getText();
		       if (text.contains("Mexico")) {
		    	   System.out.println(text);
			}
				
				
			}

	}

	}

}