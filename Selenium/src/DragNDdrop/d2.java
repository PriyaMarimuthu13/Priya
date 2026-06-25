package DragNDdrop;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class d2 {
	

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("https://jqueryui.com/slider/");
		
		ob.switchTo().frame(0);
		Actions ac=new Actions(ob);
		WebElement e1=ob.findElementById("slider");
		ac.dragAndDropBy(e1, 40, 0).build().perform();
		

		
}		

}
