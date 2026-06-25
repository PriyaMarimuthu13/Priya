package Javascriptexecuter;

import org.openqa.selenium.chrome.ChromeDriver;

public class j1 {
	
public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.gmail.com");
		
		//otherway to getting the name and url
		
		System.out.println(ob.executeScript("return document.title"));
		System.out.println(ob.executeScript("return document.URL"));
		
		
		ob.quit();
}

}
