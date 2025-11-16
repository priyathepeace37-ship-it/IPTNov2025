package com.runner;

import java.awt.event.KeyEvent;

import org.openqa.selenium.By;

import com.base.Base_Class;

public class Test_Class extends Base_Class {

			public static void testKeyboardActions() throws InterruptedException {
		        // Step 1: Open a webpage where we can type
		        driver.get("https://www.google.com");

		        // Step 2: Locate the search box and click it
		        driver.findElement(By.id("input")).click();

		        // Step 3: Type something
		        driver.findElement(By.id("input")).sendKeys("Selenium WebDriver");

		        // Step 4: Press ENTER using Robot (using our BaseClass method)
		        keyBoardActions(KeyEvent.VK_ENTER);

		        Thread.sleep(3000); // Wait for the search results to load

		        // Step 5: Press PAGE_DOWN to scroll
		        keyBoardActions(KeyEvent.VK_PAGE_DOWN);
		        Thread.sleep(1000);

		        // Step 6: Press PAGE_UP to scroll back up
		        keyBoardActions(KeyEvent.VK_PAGE_UP);
		        Thread.sleep(1000);

		        System.out.println("✅ Keyboard actions test completed successfully!");
		    }
			
			public static void main(String[] agrs) throws InterruptedException
			{
				testKeyboardActions();
	}
}
