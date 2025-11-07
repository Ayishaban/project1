package testngpkg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FileUpploadwith {
	ChromeDriver driver;
	@Test
	public void setUp() throws AWTException {
		driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span")).click();
		
		fileupload("\"C:\\Users\\ayish\\OneDrive\\ドキュメント\\Presentation.pptx\"");
	}
	public void fileupload(String filepath) throws AWTException {
		StringSelection strSelection=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection, null);
	Robot robot=new Robot();
	robot.delay(3000);
	robot.keyPress(KeyEvent.VK_CONTROL);
	robot.keyPress(KeyEvent.VK_V);
	robot.keyRelease(KeyEvent.VK_V);
	robot.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	

}
 

