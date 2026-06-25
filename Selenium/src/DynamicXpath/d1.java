package DynamicXpath;

import org.openqa.selenium.chrome.ChromeDriver;

public class d1 {
	

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.mycontactform.com");
		
		//login button -> from usertestbox 
		//source:username textbox
		//target:login button
		//syntax:sourcexpath//following::target tagname
		
		//ob.findElementByXPath("//*[@id=\"user\"]//following::input[2]").click();
		
		
		//source:login button
		//target:username textbox 
		//syntax:sourcexpath//preceding::target tagname
				
		ob.findElementByXPath("//*[@id=\'right_col_top\']/form/div/input//preceding::input[2]").sendKeys("hi");
				
		
				
		

}

}
