package Javascriptexecuter;

import org.openqa.selenium.chrome.ChromeDriver;

public class scroll {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("https://www.letskodeit.com/practice");
		
		//scroller: up and down
		//for x=0 no movement(side)
		//for y movement will be there(Height)
		
		ob.executeScript("window.scrollBy(0,document.body.scrollHeight)");//page down
		Thread.sleep(3000);
		ob.executeScript("window.scrollBy(0,-document.body.scrollHeight)");//page up
		Thread.sleep(3000);
		
		//scrolling littlebit
		

		ob.executeScript("window.scrollBy(0,500)");//page down
		Thread.sleep(3000);
		ob.executeScript("window.scrollBy(0,-500)");//page up
		Thread.sleep(3000);
		

		
		ob.quit();

		
		
		
		
		
}

}
