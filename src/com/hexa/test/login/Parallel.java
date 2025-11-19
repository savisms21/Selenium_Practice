package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parallel {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/guru99home/");
		driver.manage().window().maximize();
		//driver.switchTo().frame("a077aa5e");
		WebElement im = driver.findElement(By.xpath("//iframe[@id='a077aa5e']"));
		//driver.switchTo().frame(im);
		driver.switchTo().frame(5);
		
		WebElement iframe = driver.findElement(By.xpath("//img[@src=\"Jmeter720.png\"]"));
		iframe.click();

	}

}
