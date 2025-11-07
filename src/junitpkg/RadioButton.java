package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void radiobutton() {
		boolean b =driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input")).isSelected();
		if(b)
		{
			System.out.println("selected");
		}
		else {
			System.out.println("not selected"); 
		}
	}

}
