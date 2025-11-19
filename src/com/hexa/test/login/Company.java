package com.hexa.test.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Company {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        driver.navigate().to("https://www.amazon.in/");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
	}

}
