package surya.Ecommerce;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseClass {
    public AndroidDriver driver;
    public AppiumDriverLocalService server;

    @BeforeClass
    public void configureAppium() throws MalformedURLException, URISyntaxException {
    	server = new AppiumServiceBuilder()
    	        .usingDriverExecutable(
    	                new File("C:\\Program Files\\nodejs\\node.exe"))
    	        .withAppiumJS(
    	                new File("C:\\Users\\SRIRAM\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
    	        .withIPAddress("127.0.0.1")
    	        .usingPort(4723)
    	        .build();
    	server.start();

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554"); // or your actual device name
        options.setApp("C:\\store.apk");
       // options.setApp("C:\\General-Store.apk");
        options.setAutomationName("UiAutomator2");

        driver = new AndroidDriver(
                new URI("http://127.0.0.1:4723").toURL(),
                options);   
        }
    
    
	public void longPressAction(WebElement ele)
	{
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture",
				ImmutableMap.of("elementId",((RemoteWebElement)ele).getId(),
						"duration",2000));
	}
	
	public void scrollToEndAction()
	{
		boolean canScrollMore;
		do
		{
		 canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
			    "left", 100, "top", 100, "width", 200, "height", 200,
			    "direction", "down",
			    "percent", 3.0
			    
			));
		}while(canScrollMore);
	}
	
	
	public void swipeAction(WebElement ele,String direction)
	{
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				"elementId", ((RemoteWebElement)ele).getId(),
			 
			    "direction", direction,
			    "percent", 0.75
			));
		
		
	}
	
	
	public Double getFormattedAmount(String amount)
	{
		Double price = Double.parseDouble(amount.substring(1));
		return price;
		
	}

    @AfterClass
    public void tearDown() {
        driver.quit();
        server.stop();
    }
}
