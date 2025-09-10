package Basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import pagepkg.pageclassB;




public class baseclassB {
	
	
	
	public WebDriver driver;
	public pageclassB ob;
	
//	
	
	
	 @BeforeClass
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.biglaundry.com/qas/qa_home.php");

	        System.out.println("Driver initialized: " + driver);

	        ob = new pageclassB(driver);
//	 
	        
	    }

	 
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

	
}


