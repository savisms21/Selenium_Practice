package com.hexa.test.login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flu_Sample {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		WebElement btn = driver.findElement(By.xpath("//a[text()='Create new account']"));
		btn.click();
		
		FluentWait f=new FluentWait(driver).withTimeout(Duration.ofSeconds(50)).pollingEvery(Duration.ofSeconds(10)).ignoring(Exception.class);
		
		Object until = f.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[text()='Female']")));
		WebElement w=(WebElement)until;
		w.click();
		driver.quit();
		
		//WebElement female = driver.findElement(By.xpath("//label[text()='Female']"));
		//until.click();
		//driver.quit();

	}

}
