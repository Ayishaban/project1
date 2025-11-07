package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void linkCount()
	{
		List<WebElement> links=driver.findElements(By.tagName("a")); //to find the link count
		System.out.println("total no of links="+links.size());
		for(WebElement ele:links) {
			String link= ele.getAttribute("href");
			String linktext=ele.getText();
			System.out.println("link="+link+"-------------"+linktext);
		}
	}
	
	

}
