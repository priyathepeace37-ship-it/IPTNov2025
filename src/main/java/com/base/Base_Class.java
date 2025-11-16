package com.base;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class{
	
	public static WebDriver driver;

	    //web-driver methods
		protected static WebDriver launchBrowser(String browserName) {
			try {
				if (browserName.equalsIgnoreCase("chrome")) {
					driver = new ChromeDriver();
				} else if (browserName.equalsIgnoreCase("firefox")) {
					driver = new FirefoxDriver();
				} else if (browserName.equalsIgnoreCase("edge")) {
					driver = new EdgeDriver();
				}
			} catch (Exception e) {
				Assert.fail("Error in launching the browser");
			}
			driver.manage().window().maximize();
			return driver;
		}
		
		protected static void getUrl(String url)
		{
			try {
				driver.get(url);
				} catch (Exception e) {
					Assert.fail("Error in opening the url");
				}
		}

		//Navigation methods
		protected static void navigateTo(String url) {
			try {
					driver.navigate().to(url);
			} catch (Exception e) {
				Assert.fail("Error in navigation");
			}
		}
		
		protected static void navigate(String action) {
			try {
				if (action.equalsIgnoreCase("back")) {
					driver.navigate().back();
				} else if (action.equalsIgnoreCase("forward")) {
					driver.navigate().forward();
				} else if (action.equalsIgnoreCase("refresh")) {
					driver.navigate().refresh();
				}
			} catch (Exception e) {
				Assert.fail("Error in navigation");
			}
		}
		
		protected static void closeCurrentTab() {
			try {
				driver.close();
			} catch (Exception e) {
				Assert.fail("Error in closing the tab");
			}
		}

		
		protected static void browserTermination() {
			try {
				driver.quit();
			} catch (Exception e) {
				Assert.fail("Error in browser termination");
			}
		}
		
		//WebElement methods
		protected static void elementClick(WebElement element) {
			try {
				element.click();
			} catch (Exception e) {
				e.printStackTrace();
				Assert.fail("Error in clicking the element: " +e.getMessage());
			}
		}

		protected static void sendKeys(WebElement element, String value) {
			try {
				element.sendKeys(value);
			} catch (Exception e) {
				Assert.fail("Error in element action - valuepass");
			}
		}
		
		protected static void getData(WebElement element, String type) {
		    try {
		    	if (type.equalsIgnoreCase("title")) {
		    	String title = driver.getTitle();
		            System.out.println(title);
		    	}else if (type.equalsIgnoreCase("url")) {
		    		String url = driver.getCurrentUrl();
		            System.out.println(url);
				}else if (type.equalsIgnoreCase("text")) {
					String text = element.getText();
					System.out.println(text);
				}
		    } catch (Exception e) {
		        Assert.fail("Error in getData → " + e.getMessage());
		    }
		}

		//getAttribute
		protected static String getAttributeValue(WebElement element, String attributeName) {
		    try {
		        return element.getAttribute(attributeName);
		    } catch (Exception e) {
		        Assert.fail("Error retrieving attribute '" + attributeName + "': " + e.getMessage());
		        return null;
		    }
		}

		protected static boolean elementState(WebElement element, String elementState) {
			boolean result = false;
			try {
				if (elementState.equalsIgnoreCase("enabled")) {
					result = element.isEnabled();
					System.out.println(result);
				} else if (elementState.equalsIgnoreCase("displayed")) {
					result = element.isDisplayed();
					System.out.println(result);
				} else if (elementState.equalsIgnoreCase("selected")) {
					result = element.isSelected();
					System.out.println(result);
				}
			} catch (Exception e) {
				Assert.fail("Error in element state");
			}
			return result;
		}
		
		//JavaScriptExecutor Methods
		protected static void jsExecutor(WebElement element) {
			try {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click()",element);
			} catch (Exception e) {
				Assert.fail("Error in js executor");
			}
		}
		
		protected static void scrollUsingJs(int x , int y ) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy( " + x + "," + y +")");
		}

		protected static Object scrollUsingWebElement( WebElement element , String scrollType ) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    if( scrollType.equalsIgnoreCase("scrollIntoView") ) {
		        js.executeScript("arguments[0].scrollIntoView()" , element );
		    } else if( scrollType.equalsIgnoreCase("scrollAndClick") ) {
		        js.executeScript("arguments[0].click()" , element );
		    }
		    return js;
		}

	    public static void scrollAndSendKeysById( String idValue , String textValue ) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("document.getElementById('" + idValue +"').value = '" + textValue +"' ");
		}	
		
		//dropDowns (Select Class Methods)
		 protected static void selectByValues(WebElement element, String type, String value) {
			try {
				Select select = new Select(element);
				if (type.equalsIgnoreCase("text")) {
					select.selectByVisibleText(value);
				} else if (type.equalsIgnoreCase("index")) {
					select.selectByIndex(Integer.parseInt(value));
				} else if (type.equalsIgnoreCase("value")) {
					select.selectByValue(value);
				} else {
					System.out.println("❗ Invalid select type: " + type);
				}
			} catch (Exception e) {
				Assert.fail("Error in selecting values → " + e.getMessage());
			}
		}
		 
		 protected static String getFirstSelectedOptionText(WebElement dropdownElement) {
			    try {
			        Select select = new Select(dropdownElement);
			        return select.getFirstSelectedOption().getText();
			    } catch (Exception e) {
			        Assert.fail("Error retrieving first selected option: " + e.getMessage());
			        return null;
			    }
			}

		 protected static List<String> getAllSelectedOptionTexts(WebElement dropdownElement) {
			    try {
			        Select select = new Select(dropdownElement);
			        List<WebElement> selectedOptions = select.getAllSelectedOptions();
			        List<String> optionTexts = new ArrayList<>();
			        for (WebElement option : selectedOptions) {
			            optionTexts.add(option.getText());
			        }
			        return optionTexts;
			    } catch (Exception e) {
			        Assert.fail("Error retrieving selected options: " + e.getMessage());
			        return null;
			    }
			}

		protected static void deSelectByValues(WebElement element, String type, String value) {
			try {
				Select select = new Select(element);
				if (type.equalsIgnoreCase("text")) {
					select.deselectByVisibleText(value);
				} else if (type.equalsIgnoreCase("index")) {
					select.deselectByIndex(Integer.parseInt(value));
				} else if (type.equalsIgnoreCase("value")) {
					select.deselectByValue(value);
				} else {
					System.out.println("❗ Invalid select type: " + type);
				}
			} catch (Exception e) {
				Assert.fail("Error in selecting values → " + e.getMessage());
			}
		}
		
		protected static void printDropdownOptions(WebElement dropdownElement) {
		    try {
		        Select select = new Select(dropdownElement);
		        List<WebElement> options = select.getOptions();
		        System.out.println("Dropdown options:");
		        for (WebElement option : options) {
		            System.out.println(option.getText());
		        }
		    } catch (Exception e) {
		        Assert.fail("Error retrieving dropdown options: " + e.getMessage());
		    }
		}

		//takesScreenshot
		protected static void takeScreenShot() {
		   	 try {
		   		 Date currentDate = new Date();
		         String replace = currentDate.toString().replace(" ", "_").replace(":", "_");
		         File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		         FileHandler.copy(src, new File("C:\\Users\\P Priyadharshini\\eclipse-workspace\\Maven_Project1\\src\\test\\resources\\screenshots" +replace + ".png"));
				} catch (Exception e) {
					Assert.fail("Error while taking screenshot");
				}
		    }

		  //Switch to methods - Alert, frame, windowHandling
		  //Alert Methods
		protected static void handleAlert(String inputText, String action) {
			try {
				Alert alert = driver.switchTo().alert();
				System.out.println("capture text from alert :" + alert.getText());
				if (inputText != null && !inputText.isEmpty()) {
		             alert.sendKeys(inputText);
		             System.out.println("capture send keys text: " + inputText);
		         }
				if (action.equalsIgnoreCase("ok")) {
					alert.accept();
				} else if (action.equalsIgnoreCase("dismiss")) {
					alert.dismiss();
				}
			} catch (Exception e) {
				Assert.fail("Error in handling alert");
			}
		}
		//Frame
		protected static void switchToFrame(String type, Object value) {
		    try {
		        if(type.equalsIgnoreCase("index")) {
		            driver.switchTo().frame((int) value);
		        } else if(type.equalsIgnoreCase("id")) {
		            driver.switchTo().frame((String) value);
		        } else if(type.equalsIgnoreCase("element")) {
		            driver.switchTo().frame((WebElement) value);
		        }
		    } catch (Exception e) {
		    	Assert.fail("Error while switching to frame");
		    }
		}
		
		//windowHandles
		protected static void windowHandles(int num) {
			try {
				List<String> allWindows = new ArrayList<>(driver.getWindowHandles());
				driver.switchTo().window(allWindows.get(num));
			} catch (Exception e) {
				Assert.fail("Error in handling window→ " + e.getMessage());
			}
		}
		
		//switchTo.defaultContent()

		//Wait
		 protected static void waitImplicit(int seconds) {
		        try {
		       	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		        } catch (Exception e) {
		       	 Assert.fail("Error Occured during Implicit wait");
		        }
		        
		    } 
		    
		 protected static void waitexplicit(int seconds , WebElement element) {
		        try {
		       	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		       	 wait.until(ExpectedConditions.elementToBeClickable(element));
		       	 
		        } catch (Exception e) {
		       	 Assert.fail("Error Occured during explicit wait");
		        }
		        
		    }
   
		    //fluent wait
		 
		 //Action Class methods - Mouse and keyboard
		 protected static void actionsClickOnElement(WebElement element1, WebElement element2) {
			    try {
			        Actions actions = new Actions(driver);
			        actions.contextClick(element1).perform();
			        actions.doubleClick(element1).perform();
			        actions.moveToElement(element1).perform();
			        actions.dragAndDrop(element1, element2);
			        actions.clickAndHold(element2).perform();
			        actions.release(element2).perform();
			    } catch (Exception e) {
			    	Assert.fail("Error during actions");
			    }
			}
		 
		 protected static void keyBoardActions(int keyCode) {
			      try {
			            Robot robot = new Robot();
			            robot.keyPress(keyCode);
			            robot.keyRelease(keyCode);
			            System.out.println("Pressed key: " + KeyEvent.getKeyText(keyCode));
			        } catch (Exception e) {
			            Assert.fail("Error during Robot key press: " + e.getMessage());
			        }
			    }
				
}


