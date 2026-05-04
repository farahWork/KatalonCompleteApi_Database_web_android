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
import com.kms.katalon.core.configuration.RunConfiguration
import java.sql.Connection
import java.sql.DriverManager
import java.sql.Statement
import java.sql.ResultSet

println RunConfiguration.getProjectDir()
DbPath = RunConfiguration.getProjectDir() + "/Data Files/dummy.db"

Connection conn = DriverManager.getConnection("jdbc:sqlite:" + DbPath)
Statement st = conn.createStatement()
ResultSet rs = st.executeQuery("select * from employees")
ArrayList<Map<String, String>> mapDatabase = new ArrayList<>()

while(rs.next()) {
	Map<String,String> oneRowData = [:]
	oneRowData.put('ID', rs.getString('ID'))
	oneRowData.put('Name', rs.getString('Name'))
	oneRowData.put('Age', rs.getString('age'))
	oneRowData.put('Job', rs.getString('job'))
	mapDatabase.add(oneRowData)
}

println mapDatabase
WebUI.verifyMatch(mapDatabase.get(0).ID, "1", false)
WebUI.verifyMatch(mapDatabase.get(0).Name, "John Siemens", false)
WebUI.verifyMatch(mapDatabase.get(0).Age, "27", false)
WebUI.verifyMatch(mapDatabase.get(0).Job, "Developer", false)