package com.pageobjectmanager;

import com.pageobjectmodel.BrowseProducts;
import com.pageobjectmodel.CartPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.PlaceOrder;
import com.utility.FileReaderManager;

public class PageObjectManager {
		private LoginPage loginPage;
	    private FileReaderManager fileReader;
	    private static PageObjectManager pageObjectManager;
	    private BrowseProducts browseProducts;
	    private CartPage cartPage;
	    private PlaceOrder placeOrder;
	    
		public PlaceOrder getPlaceOrder() {
			if (placeOrder == null) {
				placeOrder = new PlaceOrder();
		      }
			return placeOrder;
		}

		public CartPage getCartPage() {
			if (cartPage == null) {
				cartPage = new CartPage();
		      }
			return cartPage;
		}

		public BrowseProducts getBrowseProducts() {
			if (browseProducts == null) {
				browseProducts = new BrowseProducts();
		      }
			return browseProducts;
		}
		
		public LoginPage getLoginPage() {
			 if (loginPage == null) {
	          loginPage = new LoginPage();
	      }
			return loginPage;
		}
		public FileReaderManager getFileReader() {
			 if (fileReader == null) {
	           fileReader = new FileReaderManager();
	      }
			return fileReader;
		}
		public static PageObjectManager getPageObjectManager() {
			  if (pageObjectManager == null) {
	            pageObjectManager = new PageObjectManager();
	        }
			return pageObjectManager;
		}

}
