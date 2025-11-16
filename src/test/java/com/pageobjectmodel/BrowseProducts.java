package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.Base_Class;
import com.interfaceelements.BrowseProductsInterfaceElements;

public class BrowseProducts extends Base_Class implements BrowseProductsInterfaceElements{	
	@FindBy(xpath = Laptop_xpath)
	private WebElement laptop;
	
	@FindBy(xpath = Product_xpath)
	private WebElement product;
	
	@FindBy(xpath = Add_to_cart_xpath)
	private WebElement addtocart;
	
	public BrowseProducts() {
		PageFactory.initElements(driver, this);
	}
	
	public void browseProduct() throws InterruptedException {
		Thread.sleep(2000);
		elementClick(laptop);
		Thread.sleep(2000);
		elementClick(product);
		Thread.sleep(2000);
		elementClick(addtocart);
		Thread.sleep(2000);
		handleAlert(null, "ok");
	}

}
