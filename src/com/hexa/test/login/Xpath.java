package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		
		WebElement username = driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']"));
		username.sendKeys("abcd123@gmail.com");
		
		WebElement pass = driver.findElement(By.xpath("//input[@aria-label='Password']"));
        pass.sendKeys("instaabcd123");
        
        WebElement login = driver.findElement(By.xpath("//button[@class=' _acan _acap _acas _aj1- _ap30']"));
        login.click();
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);
        
        String title = driver.getTitle();
        System.out.println(title);
	}

}
