package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropeDown {
ChromeDriver driver;
@Before
public void setUp() {
	driver= new ChromeDriver();
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
}
@Test
	public void dropdown()
	{
	WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
	Select daydetails=new Select(day)   ;        // want to pass value so we want to create select class  object
	  daydetails.selectByValue("01")    ;        // method call using the object
	  
	  WebElement month=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
	  Select monthdetails=new Select(month);
	  monthdetails.selectByIndex(3);
	  
	  WebElement year=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
	  Select yeardetails=new Select(year);
	  yeardetails.selectByVisibleText("2000");
	  
	}
}


