package controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Macro {
	
	private String ticketList = "./data/tickets.txt";
	private WebDriverWait wait;
	
	private void searchTicket(WebDriver driver, Scanner sc) throws Exception {
		driver.switchTo().defaultContent();
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("header")));
		driver.findElement(By.id("txtChamado")).clear();
        driver.findElement(By.id("txtChamado")).sendKeys(sc.nextLine());
        driver.findElement(By.id("buscar")).click();
	}
	
	public void changeStatusTC(String motivo, String providencias, String contato, String telefone, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
        driver.manage().window().maximize();
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        		        
		        dropstatus.selectByValue("TC");
		        
		        try {
		        	driver.findElement(By.id("motivo_altera_status")).sendKeys(motivo);
		        } catch (Exception e) {
		        	try {
		        		Select dropReason = new Select(driver.findElement(By.id("motivo_altera_status")));
				        dropReason.selectByValue("Aguardando Operador");
		        	} catch (Exception e1) {
		        		// No need of motivo TC for this client
		        	}
		        }
		        
		        try {
		        	driver.findElement(By.name("contato_agen_canc")).sendKeys(contato);
			        driver.findElement(By.name("telefone_agen_canc")).sendKeys(telefone);
			        System.out.println(contato + ", " + telefone);
		        } catch (Exception e) {
		        	// No need of contact
		        }
		        
		        driver.findElement(By.id("salvar")).click();
			}
			driver.manage().window().minimize();
			sc.close();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}
	
	public void changeStatusAG(String providencias, String data, String horaInicio, String horaFim, String contato, String telefone, String tecnico, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        dropstatus.selectByValue("AG");
		        
		        element = driver.findElement(By.name("data_agendamento"));
		        
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='" + data + "';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='" + horaInicio + "';", element);
		        
		        //Possivel BUG se a hora inicio for 23 h ou superior
		        //LocalTime start = LocalTime.parse(horaInicio);
		        //LocalTime difference  = LocalTime.parse("01:00");
		        //LocalTime horaFim = start.plusHours(difference.getHour()).plusMinutes(difference.getMinute());
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='"  + horaFim + "';", element);
		        
		        Select dropReason = new Select(driver.findElement(By.name("mot_Cancel")));
		        try {
		        	dropReason.selectByValue("CAS");
		        } catch (Exception e) {
		        	dropReason.selectByValue("ICF");
		        }
		        
		        driver.findElement(By.name("contato_agen_canc")).sendKeys(contato);
		        driver.findElement(By.name("telefone_agen_canc")).sendKeys(telefone);
		        
		        if (!tecnico.equals("")) {
		        	Select droptecnico = new Select(driver.findElement(By.name("codigo_tecnico")));
			        
			        droptecnico.selectByValue(tecnico);
		        }
		        
		        driver.findElement(By.id("salvar")).click();
			}
			sc.close();
			driver.manage().window().minimize();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}

	public void changeStatusN2(String providencias, String tecnico, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
        driver.manage().window().maximize();
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        		        
		        dropstatus.selectByValue("N2");
		        
		        if (!tecnico.equals("")) {
		        	Select droptecnico = new Select(driver.findElement(By.name("codigo_tecnico")));
			        
			        droptecnico.selectByValue(tecnico);
		        }
		        
		        driver.findElement(By.id("salvar")).click();
			}
			driver.manage().window().minimize();
			sc.close();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}
	
	public void changeStatusPS(String providencias, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
        driver.manage().window().maximize();
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        		        
		        dropstatus.selectByValue("PS");
		        
		        driver.findElement(By.id("salvar")).click();
			}
			driver.manage().window().minimize();
			sc.close();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}
	
	public void changeStatusAD(String providencias, String data, String horaInicio, String horaFim, String contato, String telefone, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        dropstatus.selectByValue("AD");
		        
		        element = driver.findElement(By.name("data_agendamento"));
		        
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='" + data + "';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='" + horaInicio + "';", element);
		      
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='"  + horaFim + "';", element);
		        
		        driver.findElement(By.name("contato_agen_canc")).sendKeys(contato);
		        driver.findElement(By.name("telefone_agen_canc")).sendKeys(telefone);			        
		        
		        driver.findElement(By.id("salvar")).click();
			}
			sc.close();
			driver.manage().window().minimize();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}
	
	public void changeStatusPR(String providencias, String data, String horaInicio, String contato, String telefone, String tecnico, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        dropstatus.selectByValue("PR");
		        
		        element = driver.findElement(By.name("data_agendamento"));
		        
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='" + data + "';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='" + horaInicio + "';", element);
		        
		        //Possivel BUG se a hora inicio for 23 h ou superior
		        LocalTime start = LocalTime.parse(horaInicio);
		        LocalTime difference  = LocalTime.parse("01:00");
		        LocalTime horaFim = start.plusHours(difference.getHour()).plusMinutes(difference.getMinute());
		      
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        jse.executeScript("arguments[0].value='"  + horaFim + "';", element);
		        
		        driver.findElement(By.name("contato_agen_canc")).sendKeys(contato);
		        driver.findElement(By.name("telefone_agen_canc")).sendKeys(telefone);
		        
		        if (!tecnico.equals("")) {
		        	Select droptecnico = new Select(driver.findElement(By.name("codigo_tecnico")));
			        
			        droptecnico.selectByValue(tecnico);
		        }
		        
		        driver.findElement(By.id("salvar")).click();
			}
			sc.close();
			driver.manage().window().minimize();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}
	
	public void changeStatusP1(String providencias, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
        driver.manage().window().maximize();
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        
		        driver.findElement(By.name("providencias")).sendKeys(providencias);
		        
		        WebElement element = driver.findElement(By.name("data_agendamento"));
		        JavascriptExecutor jse = (JavascriptExecutor)driver;
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        element = driver.findElement(By.name("hora_agendamento1"));
		        jse.executeScript("arguments[0].value='';", element);
		        
		        
		        Select dropstatus = new Select(driver.findElement(By.id("status")));
		        		        
		        dropstatus.selectByValue("P1");
		        
		        driver.findElement(By.id("salvar")).click();
			}
			driver.manage().window().minimize();
			sc.close();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}		
	}
	
	public void changeProblemContact(String contato, String defeito, WebDriver driver) throws Exception {
		File file = new File(ticketList);
        Scanner sc;
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(300));
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine())
			{
				searchTicket(driver, sc);
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[1]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")));
		        driver.findElement(By.xpath("//*[@id=\"frmChamado\"]/table[2]/tbody/tr/td[1]/input")).click();
		        driver.switchTo().defaultContent();
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("main")));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[@id=\"framesetChamado\"]/frame[2]")));
		        wait.until(ExpectedConditions.elementToBeClickable(By.id("salvar")));
		        
		        driver.findElement(By.name("contato_telefone")).clear();
		        driver.findElement(By.name("contato_telefone")).sendKeys(contato);
		        
		        driver.findElement(By.name("descricao")).clear();
		        driver.findElement(By.name("descricao")).sendKeys(defeito);
		        
		        driver.findElement(By.id("salvar")).click();
			}
			sc.close();
			driver.manage().window().minimize();
		} catch (FileNotFoundException e) {
			driver.close();
			throw new Exception ("Chamado inválido informado");
		}
	}
	
}
