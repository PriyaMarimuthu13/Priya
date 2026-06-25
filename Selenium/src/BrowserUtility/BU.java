package BrowserUtility;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class BU {
	
	public static void main(String[] args)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.gmail.com");
		
		//create an object for dimension class
		//pass desired width and height init.
		//apply it on the window.
		
		Dimension d= new Dimension(400,500);
		ob.manage().window().setSize(d);
		
		ob.quit();
	
	}
	

}
