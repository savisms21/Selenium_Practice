package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//WebElement txt = driver.findElement(By.xpath("//a[text()='Create a Page']"));
		//String text = txt.getText();
		//System.out.println(text);
		
		WebElement para = driver.findElement(By.xpath("//h2[contains(text(),'helps')]"));
        String text = para.getText();
        System.out.println(text);
	}

}
