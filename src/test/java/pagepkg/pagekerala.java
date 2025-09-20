package pagepkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pagekerala {

	WebDriver driver;
	@FindBy(xpath="/html/body/header/div[1]/div/div/a") WebElement findmenu;
	@FindBy(xpath="/html/body/header/div[1]/div/div/ul/li[8]/a") WebElement ekm;
	@FindBy(xpath="/html/body/div[4]/div/div[2]/div[1]/div/a") WebElement view;
	@FindBy(xpath="/html/body/div[4]/div/div[3]/div[1]/form/div[1]/input") WebElement name;
	@FindBy(xpath="/html/body/div[4]/div/div[3]/div[1]/form/div[2]/input") WebElement phone;
	@FindBy(xpath="/html/body/div[4]/div/div[3]/div[1]/form/div[3]/input") WebElement email;
	@FindBy(xpath="/html/body/div[4]/div/div[3]/div[1]/form/div[4]/input") WebElement msg;
	@FindBy(xpath="/html/body/div[4]/div/div[3]/div[1]/form/input") WebElement sndbutton;
	
	public pagekerala(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void PrintPageTitle()
	{
		String title=driver.getTitle();
		System.out.println("Home Pge Title is "+title);
	}
	
	public void ClickSubMenuEkm() {
		Actions act=new Actions(driver);
		act.moveToElement(findmenu).perform();   
	    ekm.click();                        
	}
	
	public void ScrollandClickViewDetails() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", view);
		Thread.sleep(1000); // just for testing
		view.click();

	}
	
	public void formFill() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", name);
		name.sendKeys("anjali");
		phone.sendKeys("9037009878");
		email.sendKeys("anju@gamil.com");
		msg.sendKeys("hello");
		sndbutton.click();
		
	}
}
