package com.runner;

	import java.io.IOException;

	import com.base.Base_Class;
	import com.pageobjectmanager.PageObjectManager;

	public class Demo_Test extends Base_Class{
		 public static void main(String[] args) throws IOException, InterruptedException {
			 launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
			 getUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		     PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		     PageObjectManager.getPageObjectManager().getBrowseProducts().browseProduct();
		     PageObjectManager.getPageObjectManager().getCartPage().cart();
		     PageObjectManager.getPageObjectManager().getPlaceOrder().PlaceOrder();
		   }

	}


	