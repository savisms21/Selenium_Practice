package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//WebElement uname = driver.findElement(By.id("email"));
		//boolean b = uname.isDisplayed();
		//System.out.println(b);
		//boolean c = uname.isEnabled();
		//System.out.println(c);
		
		//if (b==true&& c==true) {
			//uname.sendKeys("abcd@123");
		//}
WebElement acc = driver.findElement(By.xpath("//a[text()='Create new account']"));
acc.click();

Thread.sleep(2000);
WebElement gender = driver.findElement(By.xpath("(//input[@class='_8esa'])[1]"));
gender.click();

boolean b = gender.isDisplayed();
System.out.println(b);
boolean c = gender.isSelected();
System.out.println(c);
boolean d = gender.isEnabled();
System.out.println(d);
if (b==true&&c==true&&d==true) {
	System.out.println("Radio button displayed successfully");
}

	}

}
