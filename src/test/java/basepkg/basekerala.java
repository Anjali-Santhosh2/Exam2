package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

import pagepkg.pagekerala;

public class basekerala {
public WebDriver driver;
public pagekerala ob;
	@BeforeTest()
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
		ob=new pagekerala(driver);
	}
}
