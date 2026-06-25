package Javascriptexecuter;

import org.openqa.selenium.chrome.ChromeDriver;

public class zoominzoomout {
	

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.gmail.com");

		
		//normal 100, zoomin above 100 and zoomout lessthan 100
		
		ob.executeScript("document.body.style.zoom='200%'");//zoomin
		Thread.sleep(3000);
		ob.executeScript("document.body.style.zoom='100%'");//normal
		Thread.sleep(3000);
		ob.executeScript("document.body.style.zoom='50%'");//zoomout
		Thread.sleep(3000);

		
		ob.quit();
}

}
