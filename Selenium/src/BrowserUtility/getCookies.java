package BrowserUtility;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class getCookies {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.gmail.com");
		
		//cookies:temporary info stored in the browser
		// using set method we can get it 
		
		Set<Cookie> s = ob.manage().getCookies();
		System.out.println("The number of cookies are " + s.size());
		
		
		Set<Cookie> s1 = ob.manage().getCookies();
		ob.manage().deleteAllCookies();
		System.out.println("The number of cookies after the deletion " + s1.size());

		
		ob.quit();
		
		
	}

}
