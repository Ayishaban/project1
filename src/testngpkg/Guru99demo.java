package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Guru99demo {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
		
	}
	@Test
	public void rightclick()
	{
		WebElement rightclickme=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions action=new Actions(driver);
		action.contextClick(rightclickme).perform();
		driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]")).click();
		
	
		driver.switchTo().alert().accept();
		
		WebElement doubleclk=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		action.doubleClick(doubleclk).perform();
	//	doubleclk.click();
        Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		a.accept();
		System.out.println("alerttext"+alerttext);
				
		
	}

}
