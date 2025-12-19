package project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Class1_Validation extends BaseClass
{

	@Test
	public void Validate()
	{
		//validate login button
		WebElement button=driver.findElement(By.xpath("//button[text()='Login']"));
		System.out.println("button displayed: "+button.isDisplayed());
		System.out.println("button enabled: "+button.isEnabled());
		
		//validate register button
		WebElement register=driver.findElement(By.xpath("//button[text()='Register']"));
		System.out.println("register button displayed: "+register.isDisplayed());
		System.out.println("register button enabled: "+register.isEnabled());
						
		//validate search TextBox button
		WebElement TextBox=driver.findElement(By.name("search"));
		System.out.println("TextBox displayed: "+TextBox.isDisplayed());
		System.out.println("TextBox enabled: "+TextBox.isEnabled());									
	}
}
