package Javascriptexecuter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;

public class alert {

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("https://www.letskodeit.com/practice");
		
		//alert: popup or messagebox
		
		//ob.executeScript("alert('timeout')");
		//Thread.sleep(3000);
		
		// ok and cancel 
		
		ob.executeScript("window.confirm('timeout')");
		Thread.sleep(3000);
		
		//to switch our control that ok and cancel, need to create variable and store that value init.
		
		Alert A1=ob.switchTo().alert();
		//A1.accept();
		A1.dismiss();
		Thread.sleep(3000);
		
				
		ob.quit();
		
		
}

}
