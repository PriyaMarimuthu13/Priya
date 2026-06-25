package Intro;

import org.openqa.selenium.chrome.ChromeDriver;


public class Seleniumintro {

	public static void main(String[] args) throws Exception
	{
		//step1: configuring the chrome driver
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MAHIL_MITHRAN\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		//chromedriver is a builtin class and nonstatic so need to create object
		
		ChromeDriver ob=new ChromeDriver();
		//ob.manage().timeouts().pageLoadTimeout(30,TimeUnit.SECONDS);

		ob.get("http://www.gmail.com");
		
		//Maximize the window
		
		ob.manage().window().maximize();
		
		//refresh the window
		
		ob.navigate().refresh();
		
		//hold the window
		
		Thread.sleep(3000);
		
		System.out.println(ob.getTitle());
		System.out.println(ob.getCurrentUrl());
		System.out.println(ob.manage().window().getSize());
		System.out.println(ob.manage().window().getPosition());
		System.out.println(ob.getCapabilities());
		
		//close the window
		
		ob.quit();
		
		
		
	
	
	
	}
	
}
