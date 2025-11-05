package pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PharmacyPagesPageFactory extends StartupPage {

	// TC1-Locators using @FindBy annotations
	@FindBy(xpath = "//input[@id='username_id']")
	private WebElement usernameTextbox;
	
	@FindBy(xpath = "//input[@id='password']")
	private WebElement passwordTextbox;
	
	@FindBy(xpath = "//button[@id='login']")
	private WebElement signInButton;
	
	@FindBy(css = "img[class=\"logo-default\"]")
	private WebElement homepageLogo;

	// TC2-Locators
	@FindBy(xpath = "//a[@href='#/Pharmacy']")
	private WebElement pharmacyTab;

	// TC3-Locators - Dynamic xpath will be handled differently
	private By tabXpath;

	// TC4-Locators
	@FindBy(xpath = "//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/Order']")
	private WebElement orderTab;
	
	@FindBy(xpath = "//a[@href='#/Pharmacy/Order/PurchaseOrder']")
	private WebElement purchaseOrderSubTab;
	
	@FindBy(xpath = "//a[@href='#/Pharmacy/Order/GoodsReceiptList']")
	private WebElement goodsReceiptSubTab;
	
	@FindBy(id = "quickFilterInput")
	public WebElement searchBar;
	
	@FindBy(xpath = "(//input[@id='date'])[1]")
	private WebElement calendarFromDropdown;
	
	@FindBy(xpath = "(//input[@id='date'])[2]")
	private WebElement calendarToDropdown;
	
	@FindBy(xpath = "//input[@placeholder='select supplier']")
	public WebElement supplierNameDropdown;

	// TC5-Locators
	@FindBy(xpath = "//ul[@class=\"page-breadcrumb\"]//a[@href=\"#/Pharmacy/Supplier\"]")
	private WebElement supplierTab;

	// TC6-Locators
	@FindBy(id = "saveGr")
	private WebElement printReceiptButton;
	
	@FindBy(xpath = "//a[@title='Cancel']")
	private WebElement closeModalButton;

	// Additional tabs
	@FindBy(xpath = "//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/Report']")
	private WebElement reportTab;
	
	@FindBy(xpath = "//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/Setting']")
	private WebElement settingTab;
	
	@FindBy(xpath = "//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/Store']")
	private WebElement storeTab;
	
	@FindBy(xpath = "//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/SupplierLedger']")
	private WebElement supplierLedgerTab;
	
	@FindBy(xpath = "//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/SubstoreRequestAndDispatch']")
	private WebElement substoreRequestAndDispatchTab;
	
	@FindBy(xpath = "//input[@placeholder='From']")
	private WebElement agingDaysFrom;
	
	@FindBy(xpath = "//input[@placeholder='To']")
	private WebElement agingDaysTo;
	
	@FindBy(xpath = "//button[contains(text(),'OK')]")
	private WebElement okButton;
	
	@FindBy(xpath = "//div[@class='dropdown']//span[@data-hover='dropdown']")
	private WebElement filterDropdown;
	
	@FindBy(xpath = "//input[@value='complete']/../span")
	private WebElement radioButtonComplete;
	
	@FindBy(xpath = "//input[@value='all']/../span")
	private WebElement radioButtonAll;
	
	@FindBy(id = "txt_ItemName")
	private WebElement itemName;
	
	@FindBy(id = "txt_BatchNo")
	private WebElement batchNumber;
	
	@FindBy(id = "ItemQTy")
	private WebElement quantity;
	
	@FindBy(id = "GRItemPrice")
	private WebElement rate;
	
	@FindBy(id = "btn_Save")
	private WebElement saveButton;
	
	@FindBy(id = "MRP")
	private WebElement mrp;
	
	@FindBy(id = "SupplierName")
	private WebElement supplierNameDropdownId;
	
	@FindBy(id = "InvoiceId")
	private WebElement invoiceNumberField;
	
	@FindBy(id = "paymentMode")
	private WebElement paymentModeDropdown;
	
	@FindBy(id = "ExpiryDate")
	private WebElement expiryDateField;
	
	@FindBy(xpath = "(//div[@class='modelbox-div clearfix'])[2]")
	private WebElement addNewItemModal;
	
	@FindBy(xpath = "//div[@class='modelbox-div clearfix']")
	private WebElement modal;
	
	@FindBy(xpath = "//i[contains(@class,'icon-favourite')]")
	private WebElement favouriteOrStarIcon;
	
	@FindBy(css = "div[ref=\"eCenterContainer\"] div[role=\"row\"]")
	private WebElement goodReceiptTableDataRow;
	
	@FindBy(xpath = "//div[@col-id=\"GoodReceiptDate\"]/span[not(@ref=\"cbSelectAll\")]")
	private List<WebElement> actualDatesOfGoodReceiptTable;

	String pageName = this.getClass().getSimpleName();

	public PharmacyPagesPageFactory(WebDriver driver) {
		super(driver);
		// Initialize Page Factory elements
		PageFactory.initElements(driver, this);
	}

	/**
	 * @Test1.1 about this method loginTohealthAppByGivenValidCredetial()
	 * 
	 * @param : Map<String, String>
	 * @description : fill usernameTextbox & passwordTextbox and click on sign in
	 *              button
	 * @return : Boolean
	 * @author : Yaksha
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
		Boolean textIsDisplayed = false;
		try {
			commonEvents.highlightElement(usernameTextbox);
			usernameTextbox.sendKeys(expectedData.get("username"));

			commonEvents.highlightElement(passwordTextbox);
			passwordTextbox.sendKeys(expectedData.get("password"));

			commonEvents.highlightElement(signInButton);
			signInButton.click();

			textIsDisplayed = true;
		} catch (Exception e) {
			throw e;
		}
		return textIsDisplayed;
	}

	/**
	 * @Test1.2 about this method clickOnHomePageLogo()
	 * 
	 * @param : null
	 * @description : This method finds the homepage logo on the screen. If the logo
	 *              is displayed, it highlights the logo and clicks on it.
	 * @return : void
	 * @author : YAKSHA
	 */
	public void clickOnHomePageLogo() {
		try {
			if (homepageLogo.isDisplayed()) {
				commonEvents.highlight(homepageLogo);
				homepageLogo.click();
			}
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test1.3 about this method verifyTitleOfThePage()
	 * 
	 * @param : null
	 * @description : it will navigate to the URL and validate the title of the
	 *              current page.
	 * @return : String
	 * @author : YAKSHA
	 */
	public String verifyTitleOfThePage() throws Exception {
		String pageTitle = "";
		try {
			pageTitle = driver.getTitle();
			System.out.println("title of the page is  :" + pageTitle);
		} catch (Exception e) {
			throw e;
		}
		return pageTitle;
	}

	/**
	 * @Test1.4 about this method verifyURLOfThePage()
	 * 
	 * @param : null
	 * @description : it will navigate to the URL and validate the URL of the
	 *              current page.
	 * @return : String
	 * @author : YAKSHA
	 */
	public String verifyURLOfThePage() throws Exception {
		String urlofThepage = "";
		try {
			urlofThepage = driver.getCurrentUrl();
			System.out.println("URL of the page is  :" + urlofThepage);
		} catch (Exception e) {
			throw e;
		}
		return urlofThepage;
	}

	/**
	 * @Test2.1 about this method scrollDownAndClickPharmacyTab()
	 * 
	 * @param : null
	 * @description : verify the pharmacy tab, scroll to it, and click it
	 * @return : String
	 * @author : YAKSHA
	 */
	public void scrollDownAndClickPharmacyTab() throws Exception {
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].scrollIntoView(true);", pharmacyTab);
			commonEvents.highlight(pharmacyTab);
			pharmacyTab.click();
			commonEvents.waitForUrlContains("Pharmacy/Dashboard", 10);
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test2.2 about this method getPharmacyPageUrl()
	 * 
	 * @param : null
	 * @description : This method retrieves the current URL of the page to verify if
	 *              the user is on the Pharmacy page.
	 * @return : String - the current URL of the page
	 * @author : YAKSHA
	 */
	public String getPharmacyPageUrl() throws Exception {
		try {
			String titleToVerify = driver.getCurrentUrl();
			return titleToVerify;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test3 about this method verifyAndHighlightTab()
	 * @param : String tabName - The name of the tab to verify and highlight
	 * @description : This method locates the tab specified by the tabName parameter
	 *              in the Pharmacy module, highlights it, and returns true if the
	 *              tab is displayed.
	 * @return : boolean - true if the tab is displayed, false otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the tab
	 * @author : YAKSHA
	 */
	public boolean verifyAndHighlightPharmacySubModulesTab(String tabName) throws Exception {
		try {
			tabXpath = By.xpath("//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/" + tabName + "']");
			WebElement tabToHighlight = driver.findElement(tabXpath);
			commonEvents.highlight(tabToHighlight);
			return tabToHighlight.isDisplayed();
		} catch (Exception e) {
			throw e;
		}
	}

	private void setTabXpath(String tabName) {
		tabXpath = By.xpath("//ul[@class='page-breadcrumb']//a[@href='#/Pharmacy/" + tabName + "']");
	}

	/**
	 * @Test4.1, @Test5.1, @Test6.1 @Test7.1 about
	 * this method visitOrderTabUnderPharmacy()
	 * 
	 * @param : null
	 * @description : navigates the user to the order screen
	 * @return : void
	 * @author : YAKSHA
	 */
	public void visitTabUnderPharmacy(String tabName) throws Exception {
		try {
			setTabXpath(tabName);
			WebElement orderTabElement = driver.findElement(tabXpath);
			commonEvents.highlight(orderTabElement);
			orderTabElement.click();
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test4.2 about this method isOrderTabSelected()
	 * 
	 * @param : null
	 * @description : verify whether the order tab is the currently selected tab
	 * @return : boolean
	 * @author : YAKSHA
	 */
	public boolean isOrderTabSelected() throws Exception {
		try {
			commonEvents.highlight(orderTab);
			boolean orderTabSelected = orderTab.getAttribute("class").contains("active");
			return orderTabSelected;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test4.3 about this method areSubTabsUnderOrderPresent()
	 * 
	 * @param : null
	 * @description : verify all sub tabs under order are present
	 * @return : boolean
	 * @author : YAKSHA
	 */
	public boolean areSubTabsUnderOrderPresent() throws Exception {
		try {
			boolean allSubTabsPresent = false;
			if (purchaseOrderSubTab.isDisplayed() && goodsReceiptSubTab.isDisplayed()) {
				allSubTabsPresent = true;
			}
			return allSubTabsPresent;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test4.4 about this method areAgingDaysFieldsPresent()
	 * 
	 * @param : null
	 * @description : This method verifies if the 'Aging Days From' and 'Aging Days
	 *              To' fields are present and highlighted.
	 * @return : boolean - true if both fields are displayed, false otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the
	 *           fields
	 * @author : YAKSHA
	 */
	public boolean isSearchBarPresent() throws Exception {
		try {
			commonEvents.highlight(searchBar);
			return searchBar.isDisplayed();
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test4.5 about this method areDateDropdownsPresent()
	 * 
	 * @param : null
	 * @description : This method verifies if the 'From' and 'To' date dropdowns are
	 *              present and highlighted on the page.
	 * @return : boolean - true if both date dropdowns are displayed, false
	 *         otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the
	 *           dropdowns
	 * @author : YAKSHA
	 */
	public boolean areDateDropdownsPresent() throws Exception {
		try {
			boolean dateDropdownPresent = false;
			commonEvents.highlight(calendarFromDropdown);
			commonEvents.highlight(calendarToDropdown);
			if (calendarFromDropdown.isDisplayed() && calendarToDropdown.isDisplayed()) {
				dateDropdownPresent = true;
			}
			return dateDropdownPresent;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test4.6 about this method isSelectSupplierDropdownPresent()
	 * 
	 * @param : null
	 * @description : This method verifies if the 'Select Supplier' dropdown is
	 *              present and highlighted on the page.
	 * @return : boolean - true if the 'Select Supplier' dropdown is displayed,
	 *         false otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the
	 *           dropdown
	 * @author : YAKSHA
	 */
	public boolean isSelectSupplierDropdownPresent() throws Exception {
		try {
			commonEvents.highlight(supplierNameDropdown);
			return supplierNameDropdown.isDisplayed();
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test5.2 about this method verifySelectedTabIsActiveOrNot()
	 * 
	 * @param : null
	 * @description : This method verifies if the "Supplier" tab is displayed and
	 *              returns its "class" attribute value. This can be used to
	 *              determine if the tab is active or not based on its class
	 *              attributes.
	 * @return : String - the value of the "class" attribute of the "Supplier" tab
	 *         if it is displayed, an empty string otherwise
	 * @throws : Exception - if there is an issue locating or highlighting the tab,
	 *           or getting its attribute
	 * @author : YAKSHA
	 */
	public String verifySelectedTabIsActiveOrNot() throws Exception {
		String locatorAttributeValue = "";
		try {
			if (supplierTab.isDisplayed()) {
				commonEvents.highlight(supplierTab);
				locatorAttributeValue = supplierTab.getAttribute("class");
			}
		} catch (Exception e) {
			throw e;
		}
		return locatorAttributeValue;
	}

	/**
	 * @Test6.2 @Test7.2 and @Test7.3 about this method clickButtonByText()
	 * 
	 * @param buttonText : String - The text of the button to be clicked
	 * @description : This method locates a button using its text and performs a
	 *              click action on it. If the button is found and successfully
	 *              clicked, it highlights the button first. In case of failure
	 *              (e.g., button not found or click error), an error message is
	 *              printed and an exception is thrown.
	 * @return : void
	 * @throws : Exception - if there is an issue finding the button or performing
	 *           the click action
	 * @author : YAKSHA
	 */
	public void clickButtonByText(String buttonText) throws Exception {
		try {
			WebElement buttonToClick = driver.findElement(By.xpath("//button[contains(text(),'" + buttonText + "')]"));
			commonEvents.highlight(buttonToClick);
			buttonToClick.click();
		} catch (Exception e) {
			System.out.println("Either the button not found or encountered error while clicking!");
			throw e;
		}
	}

	/**
	 * @Test6.3 about this method clickPrintReceipt()
	 * 
	 * @param : null
	 * @description : This method locates the "Print Receipt" button using its
	 *              identifier and performs a click action on it. The button is
	 *              highlighted before clicking to ensure visibility. If an
	 *              exception occurs during the finding or clicking of the button,
	 *              it is re-thrown.
	 * @return : void
	 * @throws : Exception - if there is an issue finding the button or performing
	 *           the click action
	 * @author : YAKSHA
	 */
	public void clickPrintReceipt() throws Exception {
		try {
			commonEvents.highlight(printReceiptButton);
			printReceiptButton.click();
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test6.4 @Test7.6 about this method
	 * verifyMessageByText()
	 * 
	 * @param messageText - the text to match within the message element
	 * @description : This method locates a message element on the page by searching
	 *              for a paragraph (`
	 *              <p>
	 *              `) that contains the specified text (`messageText`) or has a
	 *              class `main-message`. It highlights the message element and
	 *              returns its text content. If an exception occurs while finding
	 *              or retrieving the message, it logs an error and re-throws the
	 *              exception.
	 * @return : String - the text content of the located message element
	 * @throws : Exception - if there is an issue finding the message or retrieving
	 *           its text
	 * @author : YAKSHA
	 */
	public String verifyMessageByText(String messageText) throws Exception {
		try {
			WebElement message = driver.findElement(
					By.xpath("//p[contains(@class,'main-message') or contains(text(),'" + messageText + "')]"));
			commonEvents.highlight(message);
			return message.getText();
		} catch (Exception e) {
			System.out.println("Error message didn't appear!");
			throw e;
		}
	}

	/**
	 * @Test6.5 @Test8.6 and about this method closeAddGoodReceiptModal()
	 * 
	 * @param : null
	 * @description : This method locates the "Close" button of the "Add Good
	 *              Receipt" modal using the provided XPath
	 *              (`closeModalButtonXpath`). It highlights the button and then
	 *              clicks it to close the modal. If an exception occurs while
	 *              finding or interacting with the button, it logs an error and
	 *              re-throws the exception.
	 * @return : void
	 * @throws : Exception - if there is an issue finding or clicking the "Close"
	 *           button
	 * @author : YAKSHA
	 */
	public boolean closeAddGoodReceiptModal() throws Exception {
		boolean isModalClosed = false;
		try {
			commonEvents.highlight(closeModalButton);
			closeModalButton.click();
			isModalClosed = true;
			return isModalClosed;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test7.4 about this method addGriItemWithMandatoryFieldsOnly()
	 * 
	 * @param itemName    - the name of the item to be added
	 * @param batchNumber - the batch number of the item
	 * @param quantity    - the quantity of the item
	 * @param rate        - the rate of the item
	 * @param mrp         - the MRP (Maximum Retail Price) of the item
	 * @description : This method adds an item to the GRI (Goods Receipt Inventory)
	 *              with mandatory fields only. It highlights and enters values for
	 *              item name, batch number, expiry date, quantity, rate, and MRP.
	 *              If any of these fields are not provided, they are skipped. The
	 *              method then clicks the save button. If the modal appears, it
	 *              waits for the modal to fully load.
	 * @return : void
	 * @throws : Exception - if there is any issue locating elements, entering data,
	 *           or clicking the save button
	 * @author : YAKSHA
	 */
	public void addGriItemWithMandatoryFieldsOnly(String itemNameText, String batchNumberText, String quantityText, String rateText,
			String mrpText) throws Exception {
		try {
			// Highlight and enter itemName if it's not null or empty
			if (itemNameText != null && !itemNameText.isEmpty()) {
				commonEvents.highlight(itemName);
				itemName.sendKeys(itemNameText);
				itemName.sendKeys(Keys.ENTER);
			}

			// Highlight and enter batchNumber if it's not null or empty
			if (batchNumberText != null && !batchNumberText.isEmpty()) {
				commonEvents.highlight(batchNumber);
				batchNumber.sendKeys(batchNumberText);
			}

			// Highlight and enter expiryDate (hardcoded)
			commonEvents.highlight(expiryDateField);
			expiryDateField.sendKeys("August");
			expiryDateField.sendKeys(Keys.ARROW_RIGHT);
			expiryDateField.sendKeys("2030");

			// Highlight and enter quantity if it's not null or empty
			if (quantityText != null && !quantityText.isEmpty()) {
				commonEvents.highlight(quantity);
				quantity.sendKeys(quantityText);
			}

			// Highlight and enter rate if it's not null or empty
			if (rateText != null && !rateText.isEmpty()) {
				commonEvents.highlight(rate);
				rate.sendKeys(rateText);
			}

			if (mrpText != null && !mrpText.isEmpty()) {
				commonEvents.highlight(mrp);
				mrp.sendKeys(mrpText);
			}

			// Highlight and click saveButton
			commonEvents.highlight(saveButton);
			saveButton.click();
			System.out.println("Clicked on Save Button!!");

			// Wait for the modal to appear
			if (modal.isDisplayed()) {
				commonEvents.waitTillNumberOfElementsToBe(By.xpath("//div[@class='modelbox-div clearfix']"), 5, 1);
			}
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test7.5 about this method enterMandatoryDetailsToPrintGoodReceipt()
	 * 
	 * @param invoiceNumber - the invoice number to be entered in the field
	 * @description : This method enters mandatory details required to print a good
	 *              receipt. It locates and highlights the supplier dropdown,
	 *              invoice number field, and payment mode dropdown. It then enters
	 *              the provided invoice number and selects the necessary options
	 *              from the dropdowns before clicking the print receipt button.
	 * @return : void
	 * @throws : Exception - if there is any issue locating elements, entering data,
	 *           or clicking buttons
	 * @author : YAKSHA
	 */
	public void enterMandatoryDetailsToPrintGoodReceipt(String invoiceNumber) throws Exception {
		try {
			commonEvents.highlight(supplierNameDropdownId);
			supplierNameDropdownId.click();
			supplierNameDropdownId.sendKeys(Keys.ENTER);
			
			commonEvents.highlight(invoiceNumberField);
			invoiceNumberField.click();
			invoiceNumberField.sendKeys(invoiceNumber);
			
			commonEvents.highlight(paymentModeDropdown);
			paymentModeDropdown.click();
			paymentModeDropdown.sendKeys(Keys.ENTER);
			
			commonEvents.highlight(printReceiptButton);
			printReceiptButton.click();

		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test 8.1 : Close modal by its subject name
	 * @param modalTitle : String - The title text of the modal to be closed
	 * @description : 
	 *      - Locates the modal window using the given title
	 *      - Finds and clicks the associated "Cancel" (close) button to dismiss the modal
	 * @return : void
	 * @throws : Exception - if the modal or cancel button is not found or interaction fails
	 * @author : YAKSHA
	 */
	public void closeModalBySubjectName(String modalTitle) throws Exception {
		try {
			WebElement closeModalButtonByTitle = driver.findElement(
					By.xpath("//h3/span[contains(text(),'" + modalTitle + "')]/../../a[@title='Cancel']"));
			commonEvents.highlight(closeModalButtonByTitle);
			closeModalButtonByTitle.click();
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test8.4  about this method
	 * clickViewButtonWithInvoice()
	 * 
	 * @param : String
	 * @description : Clicks on the "view" button next to a particular invoice
	 *              number
	 * @return : void
	 * @throws : Exception - if there is an issue finding or clicking the "view"
	 *           button
	 * @author : YAKSHA
	 */
	public void clickViewButtonWithInvoice(String invoiceNumber) throws Exception {
		try {
			WebElement viewButton = driver.findElement(By.xpath("//div[@col-id='InvoiceNo' and contains(text(),'"
					+ invoiceNumber + "')]/..//a[@danphe-grid-action='view']"));
			commonEvents.highlight(viewButton);
			viewButton.click();
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test8.8 about this method doesPrintContainsInvoiceNumber()
	 * 
	 * @param : String
	 * @description : Verify whether the printed report contains expected invoice
	 *              number
	 * @return : boolean
	 * @throws : Exception - if there is an issue finding or clicking the invoice
	 *           number text button
	 * @author : YAKSHA
	 */
	public boolean doesPrintContainsInvoiceNumber(String invoiceNumber) throws Exception {
		try {
			WebElement actualInvoiceNumber = driver.findElement(By.xpath("//p[contains(text(),'Invoice No: ')]/b"));
			commonEvents.highlight(actualInvoiceNumber);
			String actualInvoiceNumberText = actualInvoiceNumber.getText();
			return actualInvoiceNumberText.contains(invoiceNumber);
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test8.2 about this method
	 * clickAndEnterValueInSearchField()
	 * 
	 * @param : String
	 * @description : Enters value in the search bar
	 * @return : boolean
	 * @throws : Exception - if there is an issue finding or typing the text
	 * @author : YAKSHA
	 */
	public boolean clickAndEnterValueInSearchField(String searchData) {
		boolean isSearchBarDisplayed = false;
		try {
			isSearchBarDisplayed = isSearchBarPresent();
			System.out.println("isSearchBarDisplayed + " + isSearchBarDisplayed);
			if (isSearchBarDisplayed) {
				searchBar.clear();
				commonEvents.highlight(searchBar);
				searchBar.click();
				searchBar.sendKeys(searchData);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSearchBarDisplayed;
	}

	/**
	 * @Test8.3 @Test9.2
	 * about this method highlightAndClickOnButton()
	 * 
	 * @param : By, String
	 * @description : Highlights the provided element and clicks on it
	 * @return : boolean
	 * @throws : Exception - if there is an issue finding the element
	 * @author : YAKSHA
	 */
	public boolean highlightAndClickOnButton(By element, String buttonName) {
		boolean isButtonDisplayed = false;
		try {
			WebElement webElement = driver.findElement(element);
			if (webElement.isDisplayed()) {
				commonEvents.highlight(webElement);
				webElement.click();
				System.out.println("Clicked on " + buttonName + " button");
				isButtonDisplayed = true;
			}
		} catch (Exception e) {
			throw e;
		}
		return isButtonDisplayed;
	}

	/**
	 * @Test9.1 about this method applyDateFilter()
	 * 
	 * @param : String, String
	 * @description : Applies the date filter with date range
	 * @return : boolean
	 * @throws : Exception - if there is an issue finding or filling the date fields
	 * @author : YAKSHA
	 */
	public boolean applyDateFilter(String fromDate, String toDate) throws Exception {
		boolean isDateApplied = false;
		try {
			String fromDay, fromMonth, fromYear, toDay, toMonth, toYear;
			fromDay = fromDate.split("-")[0];
			fromMonth = fromDate.split("-")[1];
			fromYear = fromDate.split("-")[2];
			toDay = toDate.split("-")[0];
			toMonth = toDate.split("-")[1];
			toYear = toDate.split("-")[2];
			
			commonEvents.highlight(calendarFromDropdown);
			calendarFromDropdown.sendKeys(fromDay);
			calendarFromDropdown.sendKeys(fromMonth);
			calendarFromDropdown.sendKeys(fromYear);
			
			commonEvents.highlight(calendarToDropdown);
			calendarToDropdown.sendKeys(toDay);
			calendarToDropdown.sendKeys(toMonth);
			calendarToDropdown.sendKeys(toYear);
			
			commonEvents.highlight(okButton);
			okButton.click();

			isDateApplied = true;
			return isDateApplied;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test9.3 about this method verifyActualDatesAreWithinThisRange()
	 * 
	 * @param : String, String
	 * @description : Verify whether results are within the applied date range
	 * @return : boolean
	 * @throws : Exception - if there is an issue finding the actual dates within
	 *           the results
	 * @author : YAKSHA
	 */
	public boolean verifyActualDatesAreWithinThisRange(String fromDate, String toDate) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		List<WebElement> actualDatesAfterFilterApplied = actualDatesOfGoodReceiptTable;
		LocalDate from = LocalDate.parse(fromDate, formatter);
		LocalDate to = LocalDate.parse(toDate, formatter);

		for (WebElement dateElement : actualDatesAfterFilterApplied) {
			String dateText = dateElement.getText();

			LocalDate date;
			LocalDate newDate;
			try {
				date = LocalDate.parse(dateText, inputFormatter);
				newDate = LocalDate.parse(date.format(formatter), formatter);

			} catch (Exception e) {
				System.out.println("Date parsing failed for: " + dateText);
				return false;
			}

			if (newDate.isBefore(from) || newDate.isAfter(to)) {
				return false;
			}
		}
		return true;
	}
}