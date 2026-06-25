package SeleniumNavigation;

import org.openqa.selenium.chrome.ChromeDriver;

public class N1 {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.google.com"); // Step1:Visiting
		Thread.sleep(3000);
		
		ob.findElementByLinkText("Images").click(); //Step2: navigating to images page
		Thread.sleep(3000);
		
		ob.navigate().back(); // step3: coming back to the google page
		Thread.sleep(3000);
		
		ob.navigate().forward(); //step4: coming back to images page
		Thread.sleep(3000);
			
		
}		
}
