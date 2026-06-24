package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LoginPage{

	//FirefoxDriver driver;
	WebDriver driver;
	String strActualTitle = "Guru99 Bank Manager HomePage";
		
	long snapNumber = 100000L;
	String strFilePath = "./reports/Images/";
	
	// Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	// Page methods
	public void launchBrowser() {
		System.out.println("launching firefox browser"); 
		System.setProperty("webdriver.gecko.driver", "./drivers/geckodriver.exe");
		driver = new FirefoxDriver();
				
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void openApplication() throws Exception {
		// Open Website
		driver.get("http://www.demo.guru99.com/V4/");
		System.out.println("launch web page sucessfully");
		//takeSnapShot(driver, strFilePath+snapNumber+"1.jpg") ;
	}
	
	public boolean performLogin(String username, String password) throws Exception {
		// Enter User name
		driver.findElement(By.name("uid")).clear();
		driver.findElement(By.name("uid")).sendKeys(username);
								
		// Enter Password
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys(password);
										
		// Login Button
		driver.findElement(By.name("btnLogin")).click();
		
		String strGetTitle = driver.getTitle();
		if (strGetTitle.contains(strActualTitle)) {
			System.out.println("Login: Passed");
			//takeSnapShot(driver, strFilePath+snapNumber+"3.jpg") ;
			return true;
		} 
		else {
			System.out.println("Login: Failed");
			return false;
		}
	}
	
	public void closeDriver() {
		if(driver!=null) {
			driver.close();
		}
	}
			
}
