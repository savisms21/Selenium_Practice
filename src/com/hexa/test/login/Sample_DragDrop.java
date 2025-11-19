package com.hexa.test.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sample_DragDrop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		WebElement bank = driver.findElement(By.id("credit2"));
		WebElement dd = driver.findElement(By.id("bank"));
		Actions action=new Actions(driver);
		action.dragAndDrop(bank, dd).perform();

	}

}
