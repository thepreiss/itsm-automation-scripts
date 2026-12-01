package model;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeWEBDriver {
	
	private WebDriver driver;
	
	public WebDriver CreateSession() throws Exception {
		System.setProperty("webdriver.edge.driver", "./drivers/edgedriver.exe");
	    driver = new EdgeDriver();
	    driver.manage().window().minimize();
	    return driver;
	}
	
	public WebDriver DropSession() {
		driver.quit();
		return driver;
	}
}
