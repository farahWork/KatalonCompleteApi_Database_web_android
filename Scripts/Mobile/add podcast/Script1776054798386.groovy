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

Mobile.startExistingApplication('de.danoeh.antennapod', FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Mobile/android.widget.TextView - menu Langganan'), 0)

Mobile.tap(findTestObject('Mobile/add button'), 0)

Mobile.setText(findTestObject('Mobile/android.widget.EditText - searchbox'), 'podcast horor', 0)

Mobile.tap(findTestObject('Mobile/search icon'), 0, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Mobile/android.widget.TextView - Lentera Malam (Podcast Horor)'), 0, FailureHandling.STOP_ON_FAILURE)

Mobile.tap(findTestObject('Mobile/android.widget.Button - Langganan'), 0)

Mobile.tap(findTestObject('Mobile/breadcrumb'), 0)

Mobile.tap(findTestObject('Mobile/button - Hapus  arsipkan'), 0)

Mobile.tap(findTestObject('Mobile/android.widget.Button - Hapus'), 0)

Mobile.tap(findTestObject('Mobile/android.widget.Button - Hapus 2'), 0)

