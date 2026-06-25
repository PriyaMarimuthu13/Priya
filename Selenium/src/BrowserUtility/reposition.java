package BrowserUtility;

import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class reposition {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.gmail.com");
		
		//repositioning:moving window to a point
		//create an object for point class
		//pass desired x and y value
		//apply init on the window
		
		Point pt= new Point(400,600);
		ob.manage().window().setPosition(pt);
		
	}

}
