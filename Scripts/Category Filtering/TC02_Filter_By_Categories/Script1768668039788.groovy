import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import org.openqa.selenium.WebElement
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import com.kms.katalon.core.util.KeywordUtil

// Define filter categories
List<String> categories = ['Phones', 'Laptops', 'Monitors']

// Store all products before applying any filter
List<String> productsBefore = []

while (true) {

	// Get product elements from the current page
	List<WebElement> productsEl = WebUI.findWebElements(
		findTestObject('Dashboard/product_name'),
		10
	)

	// Collect unique product names
	for (WebElement el : productsEl) {
		String name = el.getText().trim()
		if (!productsBefore.contains(name)) {
			productsBefore.add(name)
		}
	}

	WebUI.comment("Collected: " + productsBefore)

	// Find Next button
	List<WebElement> nextBtns = WebUI.findWebElements(
		findTestObject('Dashboard/btn_next'),
		2
	)

	if (nextBtns.isEmpty()) {
		WebUI.comment("Next button not found. Stop pagination.")
		break
	}

	WebElement nextBtn = nextBtns[0]
	WebUI.delay(5)

	if (!nextBtn.isDisplayed()) {
		WebUI.comment("Next button is hidden or commented. Stop pagination.")
		break
	}

	nextBtn.click()
	WebUI.delay(2)
}

// Save baseline product list
GlobalVariable.allProduct = productsBefore
WebUI.comment("Products BEFORE filter: " + productsBefore)

// Loop through categories
for (String category : categories) {

	WebUI.comment("Filtering by category: ${category}")
	WebUI.click(findTestObject(
		'Dashboard/category_item',
		[('category') : category]
	))

	WebUI.delay(2)

	// Get products after filtering
	List<WebElement> productElements = WebUI.findWebElements(
		findTestObject('Dashboard/product_name'),
		10
	)

	List<String> currentProducts = []
	for (WebElement el : productElements) {
		currentProducts.add(el.getText().trim())
	}

	WebUI.comment("Products after ${category} filter: " + currentProducts)

	// Verification 1: product list should not be empty
	WebUI.verifyGreaterThan(
		currentProducts.size(),
		0
	)

	// Verification 2: filtered list should differ from previous list
	if (currentProducts.equals(productsBefore)) {
		WebUI.comment("Filtering did NOT change product list for category: " + category)
		KeywordUtil.markFailed("Product list is unchanged after applying filter: " + category)
	} else {
		WebUI.comment("Filtering successfully updated product list for category: " + category)
	}

	// Update baseline for next iteration
	productsBefore = currentProducts
}
