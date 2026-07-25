package automations;
//6/7/2026
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class driverMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.flipkart.com/");
//
//		String actualURl = driver.getCurrentUrl();
//		if (actualURl.contains("flipkart")) {
//			System.out.println("Test case Pass!!");
//		} else {
//			System.out.println("Test case fail!!");
//		}
//		  driver.quit(); 
		
		
		
	driver.get("https://www.flipkart.com/");
	String title = driver.getTitle();
	System.out.println(title);
	

	}

}
