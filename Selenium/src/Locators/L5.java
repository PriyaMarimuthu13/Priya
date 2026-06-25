package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L5 {
	
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.mycontactform.com");
		
		//xpath: xpath is a xml path language
		//two types: relative xpath and absolute xpath
		
		//absolute xpath: do not have syntax
		//starts with / and start finding the element from the root
		// we have only shortcut copy->copy full xpath
		
		//ob.findElementByXPath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[1]/input").sendKeys("hi");
		
		//relative xpath: starts with //
		//in relative xpath we have both syntax and shortcut
		//syntax: //*[@locator/attribute='value']
		
		ob.findElementByXPath("//*[@id='user']").sendKeys("Hi");
		
		ob.findElementByXPath("//*[@type='password']").sendKeys("Hello");
		
		
}

}
