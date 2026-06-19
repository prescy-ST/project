package miniproject;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Project {
	static WebElement ele;
	static WebDriver driver;
	
	static void driverSetup(String url) {
		driver = new ChromeDriver();
		driver.get(url);
	}
	
	static void productClick(String locator) {
		driver.findElement(By.cssSelector(locator)).click();
	}
	
	static void enterText(String locator, String txt) {
		driver.findElement(By.cssSelector(locator)).sendKeys(txt);;
	}

	static void screenShot(String path, String url) throws IOException {
		File dest = new File(path);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, dest);
	}
	
	public static void main(String[] args) throws IOException {
		driverSetup("https://petstore.octoperf.com/actions/Catalog.action");
		productClick("img[src='../images/fish_icon.gif']");//select product
		productClick("a[href='/actions/Catalog.action?viewProduct=&productId=FI-FW-01']");//product list
		productClick("a[href='/actions/Cart.action?addItemToCart=&workingItemId=EST-4']");//add to cart
		enterText("input[name='EST-4']","2");//quantity update
		productClick("input[name='updateCartQuantities']");//cart update
		screenShot("C:\\Users\\santo\\eclipse-workspace\\selepractice\\Screenshot\\productstore.png",
				"https://petstore.octoperf.com/actions/Cart.action?addItemToCart=&workingItemId=EST-4");//takes screenshot
		productClick("a[href='/actions/Order.action?newOrderForm=']");//checkout
		driver.close();

	}
}
