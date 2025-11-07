package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazonewindowhandler {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	
		
	}
	@Test
	public void search() throws InterruptedException {
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("phone");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span")).click();
		Thread.sleep(3000);
		
	}
	@Test
	public void tabopn() {
		String parentWindow=driver.getWindowHandle();
		driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]")).click();
		Set<String> tabbdetails=driver.getWindowHandles();
		
			for(String handle:tabbdetails) {
				if(!handle.equalsIgnoreCase(parentWindow)) {
					driver.switchTo().window(handle);
				}
		
	}
	}
}
