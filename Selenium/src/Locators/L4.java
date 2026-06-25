package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class L4 {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.mycontactform.com");
		
		//css selector: casecade style sheet
		//we have 7 ways and 1 short cut
		
		//1.combination of tagname and it    syntx:  tagname#id
		
		//ob.findElementByCssSelector("input#user").sendKeys("PriyaGanesh");
		
		//Thread.sleep(3000);
		
		//2. combination of tagname and classname   syntax: tagname.classname
		
		//ob.findElementByCssSelector("input.txt_log").sendKeys("PriyaGanesh");
		//Thread.sleep(3000);
		
		//3. tagname and attribute  syntax:  tagname[attribute='value']
		
		//ob.findElementByCssSelector("input[type='text']").sendKeys("Hello");
		//Thread.sleep(3000);
		
		//4.tagname, classname and attribute  syntax: tagname.classname[attribute='value']
		
		//ob.findElementByCssSelector("input.txt_log[type='text']").sendKeys("PriyaGanesh");
		//Thread.sleep(3000);
		
		//5.combination of tagname and prefix of attribute  syntax: tagname[attribute^='prefix value']
		
		//ob.findElementByCssSelector("input[type^='te']").sendKeys("PriyaGanesh");
		//Thread.sleep(3000);
		
		//6.combination of tagname and suffix of attribute  syntax: tagname[attribute$='suffix value']
		
		//ob.findElementByCssSelector("input[type$='xt']").sendKeys("PriyaGanesh");
		//Thread.sleep(3000);
		
		//7.combination of tagname and substring of attribute  syntax: tagname[attribute*='substring']
		
		//ob.findElementByCssSelector("input[type*='ex']").sendKeys("PriyaGanesh");
		//Thread.sleep(3000);
		
		//shortcut is copying the selector and pasting it  
		
		ob.findElementByCssSelector("#pass").sendKeys("PriyaGanesh");
		Thread.sleep(3000);
		
		
		
		
		ob.quit();
		
		


		
				
	
		
		
		
		

}
}