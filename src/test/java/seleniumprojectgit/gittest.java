package seleniumprojectgit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class gittest {
	@Test

	public void gittest() throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Downloads\\chromedriver-win64 (19)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		 driver.findElement(By.id("userName")).sendKeys("jyothi");
		 Thread.sleep(2000);
		  System.out.println("user name");
		   driver.findElement(By.xpath("//*[@id=\"userEmail\"]")).sendKeys("emai.@gmail.com");
		   Thread.sleep(2000);
		   System.out.println("email");
		    driver.findElement(By.xpath("//*[@id=\"currentAddress\"]")).sendKeys("kgr street");
		    Thread.sleep(2000);
		     System.out.println("address");
		      driver.findElement(By.xpath("//*[@id=\"permanentAddress\"]")).sendKeys("vilayil");
		      Thread.sleep(2000);
		       System.out.println("address2");
		        driver.findElement(By.linkText("Submit")).click();
		        System.out.println("submit button");
		        Thread.sleep(2000);
		         driver.findElement(By.xpath("//*[@id=\"item-1\"]/span")).click();
		          System.out.println("check box");

	}

}
