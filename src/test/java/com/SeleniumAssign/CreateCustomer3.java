
package com.SeleniumAssign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.SeleniumUtility.ConfigReader;
import com.SeleniumUtility.Utility;

public class CreateCustomer3 {

	public static void main(String[] args) throws InterruptedException {

		// Browser startup
		Utility.startup("ch");

		// Open login page
		ConfigReader.loadProperties();

		Utility.driver.get(ConfigReader.getProperty("url"));

		// Login
		Utility.driver.findElement(By.id("username")).sendKeys(ConfigReader.getProperty("username"));
		Utility.driver.findElement(By.name("pwd")).sendKeys(ConfigReader.getProperty("password"));
		Utility.click(By.id("loginButton"));

		// Navigate to Customers & Projects
		Utility.click(By.cssSelector("a[href='/snk/tasks/customer_projects.do']"));

		// Click Plus button
		Utility.click(By.cssSelector("button[class*='CustomerProjects-LeftPanelHeader-addButton']"));

		// Click New Customer
		Utility.click(By.xpath("//button[normalize-space()='New Customer']"));

		// Create Customer 1
		Utility.sendKeys(By.cssSelector(".inputFieldWithPlaceholder.newNameField.inputNameField"), "Trisha Pandey");

		Utility.sendKeys(By.cssSelector("textarea[placeholder='Enter Customer Description']"), "Manager");

		Utility.scrollToElement(By.cssSelector(".commitButtonPlaceHolder .components_button.withPlusIcon"));

		By createButton = By.cssSelector(".commitButtonPlaceHolder .components_button.withPlusIcon");

		Utility.click(createButton);

		Thread.sleep(5000);

		// Create Customer 2
		Utility.click(By.cssSelector("button[class*='CustomerProjects-LeftPanelHeader-addButton']"));

		Utility.click(By.xpath("//button[normalize-space()='New Customer']"));

		Utility.sendKeys(By.cssSelector(".inputFieldWithPlaceholder.newNameField.inputNameField"), "Shashank");

		Utility.sendKeys(By.cssSelector("textarea[placeholder='Enter Customer Description']"), "Automation qa 1");

		Utility.click(By.className("emptySelection"));

		Utility.click(By.xpath("//div[contains(@class,'cpItemRow') and normalize-space()='Big Bang Company']"));

		List<WebElement> customerDropdown = Utility.driver.findElements(By.cssSelector("input.input"));

		for (WebElement dropdown : customerDropdown) {

			if (!dropdown.isSelected()) {
				dropdown.click();
			}
		}

		Utility.scrollToElement(createButton);

		Utility.click(createButton);

		Thread.sleep(5000);

		// Create Customer 3
		Utility.click(By.cssSelector("button[class*='CustomerProjects-LeftPanelHeader-addButton']"));

		Utility.click(By.xpath("//button[normalize-space()='New Customer']"));

		Utility.sendKeys(By.cssSelector(".inputFieldWithPlaceholder.newNameField.inputNameField"), "Priyanshu");

		Utility.sendKeys(By.cssSelector("textarea[placeholder='Enter Customer Description']"), "Automation qa 2");

		Utility.click(By.className("emptySelection"));

		Utility.click(By.xpath("//div[contains(@class,'cpItemRow') and normalize-space()='Trisha Pandey']"));

		List<WebElement> customer3Dropdown = Utility.driver.findElements(By.cssSelector("input.input"));

		int[] indexes = { 0, 1, 5 };

		for (int i : indexes) {

			WebElement checkbox = customer3Dropdown.get(i);

			if (!checkbox.isSelected()) {
				checkbox.click();
			}
		}

		Utility.scrollToElement(createButton);

		Utility.click(createButton);


		// Close browser
		Utility.closeBrowser();
	}
}
