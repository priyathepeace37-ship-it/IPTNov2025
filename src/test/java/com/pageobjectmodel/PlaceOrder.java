package com.pageobjectmodel;

import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.Base_Class;
import com.interfaceelements.PlaceOrderInterfaceElements;

public class PlaceOrder extends Base_Class implements PlaceOrderInterfaceElements {	
	@FindBy(xpath = purchase_xpath)
	private WebElement purchase;
	@FindBy(xpath = Invoice_xpath)
	private List<WebElement> invoice;
	@FindBy(xpath = ClickOk_xpath)
	private WebElement button;
	@FindBy(linkText = Logout_linktext)
	private WebElement logout;
	
	public PlaceOrder() {
		PageFactory.initElements(driver, this);
	}
	public void PlaceOrder() throws InterruptedException {
		elementClick(purchase);
		Thread.sleep(2000);
		for (WebElement a:invoice)
		{
			System.out.println(a.getText());
		}
		takeScreenShot();
		Thread.sleep(2000);
		elementClick(button);
		Thread.sleep(2000);
		elementClick(logout);
	}
}
