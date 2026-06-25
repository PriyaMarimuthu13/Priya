package SeleniumMouse;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class m1 {
	
public static void main(String[] args) throws InterruptedException {
		
		//click
		//double click
		//right click
		//mouse hovering
		//click hold and release
		//drag and drop
		//drag and drop by
		//Actions
		//create an object for actions
		//pass driver instance as input
	
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver ob= new ChromeDriver();
	
	//visiting
	ob.get("http://www.mycontactform.com");
	
	//finding login
	WebElement wb= ob.findElementByName("btnSubmit");
	Actions ac=new Actions(ob);
	//ac.click(wb).build().perform();
	//ac.doubleClick(wb).build().perform();
	//ac.contextClick(wb).build().perform();
	//ac.moveToElement(wb).click().build().perform();
	ac.clickAndHold(wb).click().perform();
	Thread.sleep(3000);
	ac.release(wb).build().perform();
	

	

	
		
		
		
		
		

		
}

}
