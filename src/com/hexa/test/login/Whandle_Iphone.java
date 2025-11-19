package com.hexa.test.login;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Whandle_Iphone{

	public static void main(String[] args)  {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize(); 
		
		WebElement txt = driver.findElement(By.name("q"));
		txt.sendKeys("apple iphone 15",Keys.ENTER);
	
		WebElement iphone = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Blue, 128 GB)']"));
		iphone.click();
		
		String par = driver.getWindowHandle();
		System.out.println("par");
		
		Set<String> all = driver.getWindowHandles();
		System.out.println("all");
		
        for (String x : all) {
        	if (!par.equals(x)) {
				driver.switchTo().window(x);
			}
			
		}
            	
       WebElement addTocart = driver.findElement(By.xpath("//button[text()='Add to cart']"));
       addTocart.click(); 
	}

}
