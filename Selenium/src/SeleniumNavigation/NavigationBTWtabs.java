package SeleniumNavigation;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationBTWtabs {
	
	public static void main(String[] args) throws InterruptedException {
		

	System.setProperty("webdriver.chrome.driver","C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	//System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
    driver.get("http:\\www.google.com");
    driver.manage().window().maximize();
    
   //open seleniumeasy.com in new tab   
 driver.executeScript("window.open('https://www.mycontactform.com','_blank');");
 
 
 //get the control of first tab: driver.getwindowhandle()=> String => parent
 //get the control of both tabs: driver.getwindowhandles() s1={google, seleniumeasy.com}
 
 String parent=driver.getWindowHandle();// control will be in the parent window //google
 // collecting all the handle
  Set<String> s1 = driver.getWindowHandles();// 2(both the tabs = collected)
  //step3: iteration
 
  
// iterate through the elements present in set
  Iterator<String> I1 = s1.iterator();  // hasNext , next()

  
  while(I1.hasNext())// whether any content is there 
    {
      String child_window=I1.next();
      if(!parent.equals(child_window))// picking the seleniumeasy.com
    	  { // control is moved to child window 
        driver.switchTo().window(child_window);
        System.out.println(driver.getTitle());
        Thread.sleep(4000);
        driver.findElementByLinkText("Help").click();
        Thread.sleep(4000);
        driver.close();
      } 
    }
/*parent= google       s1={google,mycontactform}
 * first iteration:  I1 points to first element in set s1
 * while I1.hasnext-> checking 
 *     I1.next reads google.com and store in child_window 
 *       if parent!= child_window
 *          google!= google
 *          
 *second iteration: I1 points to second element in the set s1
 *while I1.hasnext-> checking
 *    I1.next reads mycontactform.com and store in child_window
 *        child_window=mycontactform
 *        if parent!=child_window
 *           google!= mycontactform.com
 *             switching control tpo mycontactform.com
 *                title
 *                4 seconds'
 *                Help linktex
 *                4 seconds
 *                close
 *                
 * third iteration: terminated
 * 
 * 
 * */

  driver.switchTo().window(parent);//google 
  System.out.println(driver.getTitle());// google
  //driver.findElement(By.linkText("Images")).click();
  Thread.sleep(5000);
  driver.findElementByLinkText("Images").click();
  Thread.sleep(5000);
  driver.quit();
}

}
