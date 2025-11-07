package pagepkg;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class CreatePage{
		WebDriver driver;
		@FindBy(xpath="//*[@id=\"reg_pages_msg\"]/a")
		WebElement createpage;
		@FindBy(xpath="//*[@id=\"blueBarDOMInspector\"]/div/div[2]/div/div/span/a")
		WebElement signup;
		@FindBy(tagName="a")
		List<WebElement>linkslist;
		
		public CreatePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}

		
		public void createpagelink() {
			createpage.click();
		}
		public String titleverification() {
			return driver.getTitle();
			
		}
		public void signupclick() {
			signup.click();
		}
		public String contentverification() {
			return driver.getPageSource();
		}
		public int linkcount() {
			return linkslist.size();
			
			
		}
		
	}
		
		

		


