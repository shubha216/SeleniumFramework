package automations;

import org.testng.annotations.Test;

public class day03 {


		
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.flipkart.com/");
	
	@Test(priority = 1)
	void Register() {
		System.out.println("Register method");
	}
	
	@Test(enabled = false)
	void Login() {
		System.out.println("Login method");
	}
	@Test(priority = 2)
	void Homepage() {
		System.out.println("Homepage method");
	}


	}
