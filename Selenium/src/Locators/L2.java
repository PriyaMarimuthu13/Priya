package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L2 {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.google.com");
		
		//Linktext
		
		//ob.findElementByLinkText("About").click();
		
		
		//Partial LinkText
		
		ob.findElementByPartialLinkText("St").click();
		
		
		
		
		
		
		
}


}
