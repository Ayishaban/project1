package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUppload {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
	}
	@Test
	public void  verifyCheckbox() {
	WebElement  checkbox=	driver.findElement(By.xpath("//*[@id=\"terms\"]"));
		boolean isChecked=checkbox.isSelected();
		if(isChecked) {
			System.out.println("checkbox is selected");
			
		}
		else {
			checkbox.click();
			
		}
	WebElement Button=	driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
	if(Button.isEnabled()) {
		System.out.println("button is enabled");
	
	}
	else {
		System.out.println("button not enabled");
	}
	Button.click();
	
		
	}

}
