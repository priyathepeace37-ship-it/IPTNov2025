package com.pageobjectmodel;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.pageobjectmanager.PageObjectManager;
import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;

	public class LoginPage extends Base_Class implements  LoginPageInterfaceElements {
		@FindBy(id = login_id)
		private WebElement login;
		@FindBy(id = username_id)
		private WebElement username;
		@FindBy(id = password_id)
		private WebElement password;
		@FindBy(xpath = signin_xpath)
		private WebElement signin;
		@FindBy(id = title_id)
		private WebElement title;

		public LoginPage() {
			PageFactory.initElements(driver, this);
		}

		public void validLogin() throws IOException, InterruptedException {
			elementClick(login);
			waitImplicit(10);
			sendKeys(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
			sendKeys(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
			elementClick(signin);
			Thread.sleep(3000);
			takeScreenShot();
		}
}
