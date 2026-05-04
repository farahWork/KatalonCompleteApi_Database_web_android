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

"navigate ke halaman orange"
WebUI.openBrowser('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.maximizeWindow()

WebUI.waitForElementPresent(findTestObject('Website/inputUsername'), 10)
WebUI.takeFullPageScreenshot()
"mengambil value username dan password untuk login yang berada di halaman"
username = WebUI.getText(findTestObject('Website/usernameValue')).replace('Username : ', '')

password = WebUI.getText(findTestObject('Website/passwordValue')).replace('Password : ', '')

"input username dan password"
WebUI.setText(findTestObject('Website/inputUsername'), username)

WebUI.setText(findTestObject('Website/inputPassword'), password)

WebUI.click(findTestObject('Website/loginButton'))

"verifikasi user berhasil login"
WebUI.waitForElementPresent(findTestObject('Website/dashboardMenu'), 10)
WebUI.verifyElementPresent(findTestObject('Website/dashboardMenu'), 3)
WebUI.takeFullPageScreenshot()

