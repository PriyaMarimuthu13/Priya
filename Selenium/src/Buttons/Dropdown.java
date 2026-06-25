package Buttons;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		//visiting
		ob.get("https://www.letskodeit.com/practice");
		
		//finding the dropdownbox and storing it in a variable
		//creating an object for select class
		//pass dropdown box as a input
		//index/value/visible text
		
		WebElement wb= ob.findElementById("carselect");
		Select s=new Select(wb);
		s.selectByIndex(1);
		s.selectByValue("honda");
		s.selectByVisibleText("Benz");
		

		
		
}
}
