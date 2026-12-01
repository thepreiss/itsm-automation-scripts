package controller;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Authentication {
	
	private String portalMainPage = "https://itsm.example.com";
	private WebDriver driver;
	private WebDriverWait wait;
	
	public void Login(int type, WebDriver startedDriver, String email) throws Exception {
		
		this.driver = startedDriver;
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(120));
				
        driver.manage().window().maximize();	
        		
        driver.get(portalMainPage);
        
        driver.findElement(By.xpath("/html/body/form/div[1]/table/tbody/tr/td/div/img")).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("continue-button")));
        
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(email + Keys.RETURN);
		
        if (type == 1) {
        	QRCodeLogin();
        } else if (type == 2) {
        	ConventionalLogin();
        }
        
        System.out.println("Waiting login process end...");
        
        try {
        	wait.until(ExpectedConditions.urlMatches("https://itsm.example.com/dashboard"));
        	
        	System.out.println("Logged!");
            
            driver.manage().window().minimize();
        } catch (Exception e) {
        	driver.quit();
        	throw new Exception("Excedded maximum login await time. Try again");
        }
	}
	
	private void QRCodeLogin() throws Exception {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        try {
        	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='qr']"))); 
            driver.findElement(By.xpath("//*[@id='qr']")).click();
            wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        } catch (Exception e) {
        	driver.quit();
        	throw new Exception("QRCode option is not available in the page!");
        }
	}
	
	private void ConventionalLogin()  throws Exception {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.id("credsDiv")));
			driver.findElement(By.id("credsDiv")).click();
			wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		} catch (Exception e) {
			driver.quit();
			throw new Exception("Credential option is not available in the page!");
		}
		
	}

}
