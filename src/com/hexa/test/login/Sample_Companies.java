package com.hexa.test.login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample_Companies {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/select-menu");
		
		WebElement cars = driver.findElement(By.id("cars"));
		Select s=new Select(cars);
		
		boolean multiple = s.isMultiple();
		System.out.println(multiple);
		
		s.selectByValue("volvo");
		s.selectByVisibleText("Audi");
		
		List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
		
		for (int i = 0; i < allSelectedOptions.size(); i++) {
			WebElement element = allSelectedOptions.get(i);
			String text = element.getText();
			System.out.println(text);
				
		}
		WebElement firstSelectedOption = s.getFirstSelectedOption();
		String text = firstSelectedOption.getText();
		System.out.println(text);
		s.deselectByVisibleText("Audi");
		s.deselectAll();
		

	}

}
