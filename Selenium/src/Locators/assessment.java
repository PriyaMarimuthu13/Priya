package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class assessment {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("https://demo.automationtesting.in/Register.html");
		
		//syntax: //*[@locator/attribute='value']
		
				//ob.findElementByXPath("//*[@type='text']").sendKeys("Priya");
				
		//ob.findElementByXPath("/html/body/section/div/div/div[2]/form/div[1]/div[2]/input").sendKeys("Marimuthu");
		
		ob.findElementByXPath("//*[@ng-model='Adress']").sendKeys("vinayagapuram,saravanampatti");

				
		

}


}
