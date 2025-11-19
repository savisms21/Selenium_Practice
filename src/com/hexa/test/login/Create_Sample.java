package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Create_Sample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebElement create = driver.findElement(By.xpath("(//a[@role='button'])[2]"));
        create.click();
        Thread.sleep(3000);
        
        WebElement fname = driver.findElement(By.name("firstname"));
        fname.sendKeys("abcdef");
        
        WebElement lname = driver.findElement(By.name("lastname"));
        lname.sendKeys("123");
        
        WebElement pno = driver.findElement(By.name("reg_email__"));
        pno.sendKeys("9123546987");
        
        WebElement pwd = driver.findElement(By.id("password_step_input"));
        pwd.sendKeys("abcd123");
        
        WebElement gender = driver.findElement(By.xpath("(//input[@type='radio'])[1]"));
        gender.click();
	}

}
