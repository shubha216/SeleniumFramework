package automations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://javabykiran.in/other/CC/");
		// driver.findElement(By.name("search[keywords]")).sendKeys("iphone");
		// driver.findElement(By.linkText("Login")).click();
//    driver.findElement(By.id("login-username")).sendKeys("shubhamjadhav925280@gmail.com");
//    driver.findElement(By.id("login-password")).sendKeys("dffsfsdfsddsdadsadf");
//    driver.findElement(By.name("submit")).click();
//   // driver.quit();
		// cssSelector
		// driver.findElement(By.cssSelector("#login-username")).sendKeys("dfhsdusdif");
		// //id #
//	driver.findElement(By.cssSelector(".button")).click();
//driver.findElement(By.cssSelector("[name='username']")).sendKeys("asjdfdf");
//x-path
		// driver.findElement(By.xpath("//input[@name'username']")).sendKeys("shubham");
		driver.findElement(By.xpath("//a[text()='Login']")).click();
		// driver.findElement(By.xpath("//input[starts-with(@id,'login-username')]")).sendKeys("hsdfdf");
		driver.findElement(By.xpath("//input[@name='username' and @id='login-username']")).sendKeys("hfasff");
		
		
		
		driver.findElement(By.xpath("//input[contains(@id,'login-password')]")).sendKeys("123456");
		
		// New XPath Examples
		driver.findElement(By.xpath("//input[contains(@id,'password')]"))
	      .sendKeys("123456");

	driver.findElement(By.xpath("//input[starts-with(@id,'login-username')]"))
	      .sendKeys("Shubham");

	driver.findElement(By.xpath("//button[@name='submit']"))
	      .click();
	}
	
	

}
