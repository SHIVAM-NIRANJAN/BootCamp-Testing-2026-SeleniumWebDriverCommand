package com.coforge.seleniumWebDriverCommand;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MultipleBrowserDemo {
	
	
	WebDriver Driver;
	String ChromeBaseUrl = "https://www.selenium.dev/downloads/";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com/";
	String EdgeBaseurl="https://testng.org/";
	
	@Test(priority = 2)
	public void ChromeTest() {
	       Driver = new ChromeDriver();
	       Driver.get(ChromeBaseUrl);
	       Driver.manage().window().maximize();
	       
	       String expectedTitle ="Downloads | Selenium";
	       String actualTitle = Driver.getTitle();
	       String url = Driver.getCurrentUrl();
	       int urlLength = url.length();
	       System.out.println("Current url :" +url);
	       System.out.println("URL Length :" +urlLength);
	       
	       if(actualTitle.equals(expectedTitle)) {
	    	   System.out.println("Title matched : TestScript Passed :Did a Wonderful Job .......!");
	    	   
	       }else {
	    	   System.out.println("Title not matched : TestScript Failed  .......!");
	    	   
	       }
	       
	       String actualURL = url;
	       String expectedURL = Driver.getCurrentUrl();
	       Driver.navigate().refresh();
	       if(actualURL.equals(expectedURL)) {
	    	   System.out.println("URL matched : TestScript Passed :Did a Wonderful Job .......!"); 
	       }else {
	    	   System.out.println("URL not matched : TestScript Failed  .......!");  
	       }
	       Driver.quit();
	       
		
		

	}
	@Test(priority = 1)
	
   public void EdgeTest() {
	   Driver = new EdgeDriver();
       Driver.get(EdgeBaseurl);
       Driver.manage().window().maximize();
       
       String expectedTitle ="TestNG Documentation";
       String actualTitle = Driver.getTitle();
       String url = Driver.getCurrentUrl();
       int urlLength = url.length();
       System.out.println("Current url :" +url);
       System.out.println("URL Length :" +urlLength);
       
       if(actualTitle.equals(expectedTitle)) {
    	   System.out.println("Title matched : TestScript Passed :Did a Wonderful Job .......!");
    	   
       }else {
    	   System.out.println("Title not matched : TestScript Failed  .......!");
    	   
       }

       String actualURL = url;
       String expectedURL = Driver.getCurrentUrl();
       Driver.navigate().refresh();
       if(actualURL.equals(expectedURL)) {
    	   System.out.println("URL matched : TestScript Passed :Did a Wonderful Job .......!"); 
       }else {
    	   System.out.println("URL not matched : TestScript Failed  .......!");  
       }
       Driver.quit();
       
       
		
		
	}
	@Test(priority = 3)

    public void Firefox() {
    	Driver = new FirefoxDriver();
	       Driver.get(FirefoxBaseUrl);
	       Driver.manage().window().maximize();
	       String expectedTitle ="Holland & Barrett - The UK's Leading Health & Wellness Store";
	       String actualTitle = Driver.getTitle();
	       String url = Driver.getCurrentUrl();
	       int urlLength = url.length();
	       System.out.println("Current url :" +url);
	       System.out.println("URL Length :" +urlLength);
	       
	       if(actualTitle.equals(expectedTitle)) {
	    	   System.out.println("Title matched : TestScript Passed :Did a Wonderful Job .......!");
	    	   
	       }else {
	    	   System.out.println("Title not matched : TestScript Failed  .......!");
	    	   
	       }

	       String actualURL = url;
	       String expectedURL = Driver.getCurrentUrl();
	       Driver.navigate().refresh();
	       if(actualURL.equals(expectedURL)) {
	    	   System.out.println("URL matched : TestScript Passed :Did a Wonderful Job .......!"); 
	       }else {
	    	   System.out.println("URL not matched : TestScript Failed  .......!");  
	       }
	       Driver.quit();
	       

		
	}
}
