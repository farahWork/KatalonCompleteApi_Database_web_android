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
import groovy.json.JsonSlurper

name = "test name"
age = "28"
salary = 'IDR 6500000'

"kirim request"
response = WS.sendRequest(findTestObject('API/createEmployee', [('name') : name, ('age') : age, ('salary') : salary]))

"verify response status code = 200 (berhasil)"
WS.verifyResponseStatusCode(response, 200)

"mengubah response ke data map"
def responseBody = response.getResponseText()
def mapData = new JsonSlurper().parseText(responseBody)
println mapData

"verify data response sudah sesuai dengan input"
WS.verifyMatch(mapData.data.name, name, false)
WS.verifyMatch(mapData.data.salary, salary, false)
WS.verifyMatch(mapData.data.age, age, false)


