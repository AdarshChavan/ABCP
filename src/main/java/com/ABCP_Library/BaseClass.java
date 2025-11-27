package com.ABCP_Library;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {


	public static WebDriver driver;
	public static FirefoxOptions firefoxOption;
	public static FirefoxProfile ffprofile;
	public static EdgeOptions Edgeoption;
	public static WebDriver InitializeBrowser() throws IOException {
		String browser = UtilityClass.GetData("Browser");
		System.out.println("Browser parameter received in setup: " + browser);
		ChromeOptions option;

	    try {
	        if (browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            option = new ChromeOptions();
	            option.addArguments("disable-infobars");
	            option.addArguments("--disable-notifications");
	            option.addArguments("--disable-extensions");
	            option.addArguments("--disable-gpu");
	            option.addArguments("--disable-dev-shm-usage");
	            option.addArguments("--no-sandbox");
	            option.addArguments("--remote-allow-origins=*");
	            option.addArguments("--window-size=1920,1080");

	            driver = new ChromeDriver(option);
	            System.out.println("Chrome driver started successfully!");

	        } else if (browser.equalsIgnoreCase("firefox")) {
	            WebDriverManager.firefoxdriver().setup();
	            firefoxOption = new FirefoxOptions();
	            ffprofile = new FirefoxProfile();
	            ffprofile.setPreference("dom.webnotifications.enable", false);
	            firefoxOption.setProfile(ffprofile);

	            driver = new FirefoxDriver(firefoxOption);
	            System.out.println("Firefox driver started successfully!");

	        } else if (browser.equalsIgnoreCase("edge")) {
	            WebDriverManager.edgedriver().setup();
	            Edgeoption = new EdgeOptions();
	            Edgeoption.addArguments("start-maximized");
	            Edgeoption.addArguments("disable-infobars");
	            Edgeoption.addArguments("--disable-notification");
	            Edgeoption.addArguments("--disable-extensions");
	            Edgeoption.addArguments("--disable-dev-shm-usage");
	            Edgeoption.addArguments("--remote-debugging-port=9222");
	            Edgeoption.addArguments("--remote-allow-origins=*");

	            driver = new EdgeDriver(Edgeoption);
	            System.out.println("Edge driver started successfully!");
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get(UtilityClass.GetData("url"));
	        System.out.println("Current URL: " + driver.getCurrentUrl());

	    } catch (IllegalStateException e) {
	        System.out.println(e.getMessage());
	    }

	    return driver;
	}




}
