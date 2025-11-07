package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandle {
	WebDriver driver;
	@BeforeTest
	public void beforeTest() {
		driver= new ChromeDriver();
		driver.get("http://demo.guru99.com/popup.php");
	}
	@Test
	public void test() {
		String ParentWindow=driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		Set<String> tabbdetails=driver.getWindowHandles();
		for(String handle:tabbdetails) {
			if(!handle.equalsIgnoreCase(ParentWindow)) {
				driver.switchTo().window(handle);
				driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc1210@gamil.com");
				driver.close();
			}
		}
		
			driver.switchTo().window(ParentWindow);
			
		}
	}



