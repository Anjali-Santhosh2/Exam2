package testpkg;

import org.testng.annotations.Test;

import basepkg.basekerala;

public class testkerela extends basekerala{

	@Test(priority=1)
	public void printTitle() {
		ob.PrintPageTitle();
		ob.ClickSubMenuEkm();
		driver.navigate().back();
	}
	
	@Test(priority=2)
	public void ClickView() throws InterruptedException {
		ob.ScrollandClickViewDetails();
		driver.navigate().back();
	}
	
	@Test(priority=3)
	public void form() throws InterruptedException{
		ob.formFill();
	}
}
