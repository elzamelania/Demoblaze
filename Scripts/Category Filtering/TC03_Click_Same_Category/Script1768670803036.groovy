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
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import com.kms.katalon.core.util.KeywordUtil

// Click Phones category multiple times
for (int i = 1; i <= 3; i++) {
	WebUI.click(findTestObject('Dashboard/category_phones'))
	WebUI.delay(1)
}

// Get products after repeated clicks
List<WebElement> clickedProducts = WebUI.findWebElements(
	findTestObject('Dashboard/product_name'),
	10
)

// Verification 1: products should be displayed
WebUI.verifyGreaterThan(
	clickedProducts.size(),
	0
)

// Convert WebElements to product names
List<String> productNames = []
for (WebElement el : clickedProducts) {
	productNames.add(el.getText().trim())
}

// Verification 2: no duplicate products should exist
if (productNames.unique().size() != productNames.size()) {
	WebUI.comment("Duplicate products detected after repeated category clicks")
	KeywordUtil.markFailed("Product list contains duplicate items after clicking Phones category multiple times")
} else {
	WebUI.comment("No duplicate products detected after repeated category clicks")
}
