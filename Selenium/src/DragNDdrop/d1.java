package DragNDdrop;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class d1 {
	
public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		
		ob.get("https://jqueryui.com/droppable/");
		
		//web elements should present inside the frame
		//need to switch our control to that frame
		// we can find the element by using id, name,index
		//index starts with index:0
		
		ob.switchTo().frame(0);
		Actions ac=new Actions(ob);
		WebElement e1=ob.findElementById("draggable");
		WebElement e2=ob.findElementById("droppable");
		ac.dragAndDrop(e1, e2).build().perform();

		


}
}