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
import org.openqa.selenium.Keys as Keys

import org.openqa.selenium.WebElement

// Refresh the page
WebUI.refresh()
WebUI.delay(5)

// Store products after page refresh
List<String> afterRefresh = []

while (true) {

    // Get product elements from the current page
    List<WebElement> productsEl = WebUI.findWebElements(
        findTestObject('Dashboard/product_name'),
        10
    )

    // Collect unique product names
    for (WebElement el : productsEl) {
        String name = el.getText().trim()
        if (!afterRefresh.contains(name)) {
            afterRefresh.add(name)
        }
    }

    // Log collected products so far
    WebUI.comment("Collected: " + afterRefresh)

    // Find Next button element
    List<WebElement> nextBtns = WebUI.findWebElements(
        findTestObject('Dashboard/btn_next'),
        2
    )

    // Stop pagination if Next button is not found
    if (nextBtns.isEmpty()) {
        WebUI.comment("Next button not found. Stop pagination.")
        break
    }

    WebElement nextBtn = nextBtns[0]

    WebUI.delay(5)

    // Stop pagination if Next button exists but is not displayed
    if (!nextBtn.isDisplayed()) {
        WebUI.comment("Next button is hidden or commented. Stop pagination.")
        break
    }

    // Click Next button to navigate to the next page
    nextBtn.click()
    WebUI.delay(2)
}

// Log baseline and refreshed product lists
WebUI.comment("List1 (GlobalVariable): " + GlobalVariable.allProduct)
WebUI.comment("List2 (current): " + afterRefresh)

// Verify product list after refresh matches default state
//assert GlobalVariable.allProduct.equals(afterRefresh) : "Lists mismatch!"
WebUI.verifyEqual(
	GlobalVariable.allProduct,
	afterRefresh,
	FailureHandling.CONTINUE_ON_FAILURE
)

