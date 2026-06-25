package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L1 {
	

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.mycontactform.com");
		
		//Locators: Identify particular element
		// 8 types of locators
		//id, name, classname, linktext, partial linktext, tagname, xpath, css
		
		
		//ById
		ob.findElementById("user").sendKeys("Dhivyakarthi123");
		
		//ByName
		ob.findElementByName("pass").sendKeys("12345");
		
		//className ClassName is not preferable in real time since that is not unique
		ob.findElementByClassName("btn_log").click();
		
		//LinkText
		
		ob.findElementByLinkText("Pricing").click();

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}

}
