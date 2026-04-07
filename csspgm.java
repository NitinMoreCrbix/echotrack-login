package abc;

import org.openqa.selenium.By;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class csspgm {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		
		WebElement username = driver.findElement(By.cssSelector("input[type=\"text\"]"));
		username.sendKeys("Nitin");
		
		WebElement password = driver.findElement(By.cssSelector("input[placeholder=\"Password\"]"));
		password.sendKeys("Nitin@123");
		
		WebElement loginBtn = driver.findElement(By.cssSelector("input[type=\"submit\"]"));
		loginBtn.sendKeys(Keys.ENTER);
		
		WebElement errMsg = driver.findElement(By.cssSelector("span[id=\"lblMsg\"]"));
		String msg = errMsg.getText();
		System.out.println("Error Message: "+msg);
	}

}
