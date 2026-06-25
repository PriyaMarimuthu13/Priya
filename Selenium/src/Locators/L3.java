package Locators;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class L3 {
	

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("http://www.gmail.com");
		
		//tag name: cannot be used to find single element, more than one element ie collection of elements
		//for counting the images the tagname is "img"
		//for counting the links the tagname is "a" (common for all web pages)
		
		List<WebElement> l1= ob.findElementsByTagName("img");
		System.out.println("The total number of images are " + l1.size());
		
		List<WebElement> l2= ob.findElementsByTagName("a");
		System.out.println("The total number of links are " + l2.size());
		
		List<WebElement> l3= ob.findElementsByTagName("input");
		System.out.println("The total number of inputs are " + l3.size());
		
		
		
		
		
		
		
	}

}
