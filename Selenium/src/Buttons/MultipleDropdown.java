
package Buttons;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleDropdown {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		//visiting
		ob.get("https://www.letskodeit.com/practice");
		
		WebElement wb= ob.findElementById("multiple-select-example");
		Select s=new Select(wb);
		s.selectByIndex(1);
		s.selectByValue("orange");
		s.selectByVisibleText("Peach");
		Thread.sleep(3000);
		s.deselectByIndex(2);
		s.deselectByValue("Peach");
		s.deselectByVisibleText("orange");
		
		

}

}
