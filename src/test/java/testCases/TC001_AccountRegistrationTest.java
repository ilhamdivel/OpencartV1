package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;
import utilities.DataGenerator;

public class TC001_AccountRegistrationTest extends BaseClass {

	private static final String SUCCESS_MESSAGE = "Your Account Has Been Created!";
	@Test(description = "Verify user can successfully register a new account", groups={"Regression","Master"})
	public void verifyAccountRegistration() {
		getLogger().info("==========START REGISTRATION==========");

		// 1. Generate data
		final String firstName = DataGenerator.getFirstName();
		final String lastName = DataGenerator.getLastName();
		final String email = DataGenerator.getEmail();
		final String password = DataGenerator.getPassword();

		// Log data yang di-generate untuk keperluan debugging jika tes gagal
		getLogger().debug("Generated test data - First Name: {}, Last Name: {}, Email: {}", firstName, lastName, email);

		// 2. Navigate to registration page
		HomePage hp = new HomePage(driver);
		getLogger().info("Navigating to My Account page.");
		hp.clickMyAccount();
		getLogger().info("Navigating to Registration page.");
		hp.clickRegister();

		// 3. Fill the registration form
		RegistrationPage rp = new RegistrationPage(driver);
		getLogger().info("Filling the registration form.");
		rp.setFirstName(firstName);
		rp.setLastName(lastName);
		rp.setEmail(email);
		rp.setPassword(password);
		rp.clickAgree();
		rp.clickContinue();

		// 4. Verify the result
		String confirmMsg = rp.getConfirmationMsg();
		Assert.assertNotNull(confirmMsg, "Confirmation message should not be null after registration.");
		Assert.assertFalse(confirmMsg.trim().isEmpty(), "Confirmation message should not be empty after registration.");
		Assert.assertEquals(confirmMsg.trim(), SUCCESS_MESSAGE,
				"Unexpected confirmation message; registration may have failed or email already exists.");
		getLogger().info("Verification PASSED: Account successfully created.");

		getLogger().info("==========END REGISTRATION==========");

	}

}
