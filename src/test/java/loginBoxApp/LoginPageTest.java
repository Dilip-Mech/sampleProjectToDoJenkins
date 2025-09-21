package loginBoxApp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginPageTest {


	@Test
	public void loginTest() {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://account.box.com/login");
		
		driver.quit();
	}





}
