package com.pageobjectmodel;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.Base_Class;
import com.interfaceelements.CartInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class CartPage extends Base_Class implements CartInterfaceElements {
	@FindBy(xpath = Cart_xpath )
	private WebElement cart;
	@FindBy(xpath = Placeorder_xpath )
	private WebElement placeorder;
	@FindBy(xpath = Name_xpath )
	private WebElement name;
	@FindBy(xpath = Country_xpath )
	private WebElement country;
	@FindBy(id = City_id )
	private WebElement city;
	@FindBy(xpath = Creditcard_xpath )
	private WebElement creditcard;
	@FindBy(id = Month_id )
	private WebElement month;
	@FindBy(xpath = Year_xpath )
	private WebElement year;
	public CartPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void cart() throws IOException, InterruptedException {
		elementClick(cart);
		Thread.sleep(2000);
		takeScreenShot();
		elementClick(placeorder);
		sendKeys(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
		sendKeys(country, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
		sendKeys(city, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
		sendKeys(creditcard, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("creditcard"));
		sendKeys(month, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
		sendKeys(year, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));	
	}

		

}
