

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Base_Class {
	public static WebDriver driver;
	public static void getBrowser(String Browsername) {
		try {
			if (Browsername.equalsIgnoreCase("Chrome")) {
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\SAVITHA\\eclipse-workspace\\Selenium_Project1\\src\\Driver\\chromedriver.exe");
				 driver=new ChromeDriver();
				
				
			}else if (Browsername.equalsIgnoreCase("ie")) {
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\SAVITHA\\eclipse-workspace\\Selenium_Project1\\src\\Driver\\IEdriver.exe");
				driver=new InternetExplorerDriver();
					
				
			}
			else {
				System.out.println("Invalid Browser");
			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(6, TimeUnit.SECONDS);
		} 
		
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		}
	public static void url(String url) {
			try {
				driver.get(url);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	public static void click(WebElement ele ) {
		try {
			ele.click();
			ele.isEnabled();
			ele.isDisplayed();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static void MouseHover() {
		try {
			WebElement mouse = driver.findElement(By.xpath("//a[@role='button']"));
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static void currentUrl() {
		try {
			driver.getCurrentUrl();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static  void forward() {
		try {
			driver.navigate().forward();
			driver.navigate().back();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static  void refresh() {
		try {
			driver.navigate().refresh();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static void navigateTo(String url) {
		try {
			driver.navigate().to(url);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static  void close() {
		try {
			driver.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static void quit() {
		try {
			driver.quit();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public static void Title() {
    try {
		driver.getTitle();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
     
     	
	}
	
	


