package StepDefinitions;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import config.PropertyReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.*;
import utils.SeleniumUtils;

public class LoginPageTest extends BaseTest {

    LoginPage lp;
    HomePage hp;
    DesktopPage dp;
    AddressBookPage abp;
    ShoppingPage sp;
    RegisterPage rp;

    @Before
    public void setUp() throws InterruptedException {
        launchBrowser(); // ✅ Launch browser from BaseTest
        lp = new LoginPage(driver);// ✅ Initialize after driver is ready
        hp = new HomePage(driver);
        dp = new DesktopPage(driver);
        abp = new AddressBookPage(driver);
        sp = new ShoppingPage(driver);
        rp = new RegisterPage(driver);
    }
                        // ================= REGISTER PAGE ===================

    @Given("user navigates to Register Page")
    public void user_navigates_to_register_page() throws InterruptedException {
        rp.RegisterButton();
        test.log(Status.PASS, "Navigated to Register Page successfully");
    }

    @When("Verify the RegisterPage Title")
    public void verify_the_register_page_title() {
        Assert.assertEquals(rp.RegisterPageTitleValidation(), PropertyReader.get("expected_pagetitle"));
        test.log(Status.PASS, "Register Page title verified successfully");
    }

    @Then("Enter Valid details")
    public void enter_valid_details() {
        rp.DetailsFill();
        test.log(Status.PASS, "Entered valid registration details successfully");
    }
                      // ================= LOGIN PAGE ===================
    @Given("Verify the Loginpage title")
    public void verify_the_loginpage_title() throws InterruptedException {
        lp.LoginButton();
        Assert.assertEquals(lp.loginTitleValidation(),PropertyReader.get("LoginTitle"));
        test.log(Status.PASS, "Login Page title verified successfully");
    }

    @Then("User logged into the application")
    public void user_logged_into_the_application() throws InterruptedException {
        test.info("Test Started:" + "user logging using valid username and password");
        lp.LoginIntoTheApp(); // ✅ Assuming this handles login
        test.log(Status.PASS, "Login Successful");
    }

                   // ================= HOME PAGE ===================

    @Given("user should see the correct title")
    public void user_should_see_the_correct_title() throws InterruptedException {
        lp.LoginIntoTheApp();
        String actualvalue = hp.getHomePageTitle();
        Assert.assertEquals(actualvalue,PropertyReader.get("HomeTitle"));
        test.log(Status.PASS, "Home Page Title validated");
    }

    @When("user check All Link and Button")
    public void user_check_all_link_and_button() {
        // Page Title Check
        String actualvalue = hp.getHomePageTitle();
        Assert.assertEquals(actualvalue,PropertyReader.get("HomeTitle"));

        // My Account section checks
        Assert.assertTrue(hp.EditIformation(), "MissMatch");
        Assert.assertTrue(hp.ChangePassword(), "MissMatch");
        Assert.assertTrue(hp.getModifyAddress(), "MissMatch");
        Assert.assertTrue(hp.getModifywish(), "MissMatch");

        // My Orders section checks
        Assert.assertTrue(hp.getOrderhistroy(), "MissMatch");
        Assert.assertTrue(hp.getdownload(), "MissMatch");
        Assert.assertTrue(hp.getyorrewardp(), "MissMatch");
        Assert.assertTrue(hp.getViewyorRetrun(), "MissMatch");
        Assert.assertTrue(hp.getyourTanc(), "MissMatch");
        Assert.assertTrue(hp.getrecpayment(), "MissMatch");

        // Affiliate & Newsletter
        Assert.assertTrue(hp.getaffiliateAccount(), "MissMatch");
        Assert.assertTrue(hp.getsubscribe(), "MissMatch");

        // Right Menu Options
        Assert.assertTrue(hp.MyAccount(), "MissMatch");
        Assert.assertTrue(hp.EditAccount(), "MissMatch");
        Assert.assertTrue(hp.Password(), "MissMatch");
        Assert.assertTrue(hp.AddressBook(), "MissMatch");
        Assert.assertTrue(hp.getwishList(), "MissMatch");
        Assert.assertTrue(hp.getOrderHistroy(), "MissMatch");
        Assert.assertTrue(hp.getDownalods(), "MissMatch");
        Assert.assertTrue(hp.getRPayement(), "MissMatch");
        Assert.assertTrue(hp.getReturn(), "MissMatch");
        Assert.assertTrue(hp.getTransaction(), "MissMatch");
        Assert.assertTrue(hp.getNewsletter(), "MissMatch");
        Assert.assertTrue(hp.getlogout(), "MissMatch");
        test.log(Status.PASS, "product Title validated");

    }

    @Then("Verify password change functionality")
    public void verify_password_change_functionality() {
        hp.setFunctionofpass();
        test.log(Status.PASS, "Password change functionality verified successfully");
    }

                     // ================= DESKTOP PAGE ===================

    @Given("user navigates to Desktop Page")
    public void user_navigates_to_desktop_page() throws InterruptedException {
        lp.LoginIntoTheApp();//Login page
        dp.getdesktop();
        test.log(Status.PASS, "Navigates to Desktop Page successfully");
    }

    @When("Verify the DesktopPage Title")
    public void verify_the_desktop_page_title() {
        Assert.assertEquals(dp.getDesktopTitle(),PropertyReader.get("DesktopTitle"));
        test.log(Status.PASS, "Desktop Page title verified successfully");
    }

    @Then("Verify desktop items are displayed")
    public void verify_desktop_items_are_displayed() {
        Assert.assertTrue(dp.getItemsareDisplayed());
        Assert.assertTrue(dp.getDesktopItemsCount() > 0);
        test.log(Status.PASS, "Desktop items are verified successfully");
    }

    @Then("user Add item to AddtoCard and WishList")
    public void user_add_item_to_AddtoCard_and_wishlist() throws InterruptedException {
        Assert.assertTrue(dp.AddtoCardOneItem(),"Miasmatch");
        Assert.assertTrue(dp.AddtoWishListOneItem(),"Mismatch");
        Assert.assertTrue(dp.CompareProduct(),"Mismatch");
        test.log(Status.PASS, "Add AddtoCard and WishList are verified successfully");
    }

                    // ================= SHOPPING PAGE ===================

    @Given("user navigates to Shopping Page")
    public void user_navigates_to_shopping_page() throws InterruptedException {
        lp.LoginIntoTheApp();
        Assert.assertTrue(sp.getShoppingPage(),"Mismatch");
        test.log(Status.PASS, "Navigate to Shopping Page successfully");

    }

    @When("Verify the ShoppingPage Title")
    public void verify_the_shopping_page_title() {
        Assert.assertEquals(sp.getShoppingTitle(),PropertyReader.get("shoppingTitle"));
        test.log(Status.PASS, "Shopping Page title verified successfully");
    }

    @Then("user can update cart")
    public void user_can_update_cart() throws InterruptedException {
        Assert.assertEquals(sp.getDtails(),PropertyReader.get("text"));
        Assert.assertTrue(sp.getButtonenable(),"Mismatch");
        sp.setUpdate();
        test.log(Status.PASS, "update cart verified successfully");
    }

    @Then("user can check delivery cost")
    public void user_can_check_delivery_cost() throws InterruptedException {
        Assert.assertTrue(sp.DeliveryCost(),"Mismatch");
        test.log(Status.PASS, "DeliveryCost verified successfully");
    }

               // ================= ADDRESS BOOK PAGE ===================

    @Given("user navigates to Address Book Page")
    public void user_navigates_to_address_book_page() throws InterruptedException {
        lp.LoginIntoTheApp();
        Assert.assertTrue(abp.AddressBookButton(),"Mismatch");
        abp.getAddressBook();
        test.log(Status.PASS, "Navigate to AddressBook Page successfully");
    }

    @When("Verify the AddressBookPage Title")
    public void verify_the_address_book_page_title() {
        Assert.assertEquals(abp.getAddressTitle(),PropertyReader.get("AddressTitle"));
        test.log(Status.PASS, "AddressBook Page title verified successfully");
    }

    @Then("Check All Button is Enable")
    public void check_all_button_is_enable() throws InterruptedException {
        Assert.assertTrue(abp.NewAddressBookButton());
        Assert.assertTrue(abp.EditAddressBookButton());
        Assert.assertTrue(abp.DeleteAddressBookButton());
        abp.getOldAddress();
        test.log(Status.PASS, "Button verified successfully");
    }

    @And("user can set edit details")
    public void user_can_set_edit_details() {
        abp.setAddressBook();
        Assert.assertTrue(abp.setAddressFill());
        test.log(Status.PASS, "Edit details verified successfully");
    }

    @Given("User Enter the username {string} and password {string}")
    public void userEnterTheUsernameAndPassword(String username, String password) {
        lp.getUsernameField().sendKeys(username);
        test.log(Status.PASS,"Entered username"+username);
        lp.getPasswordField().sendKeys(password);
        test.log(Status.PASS,"Entered password"+password);
        SeleniumUtils.screenshot(driver,"Mulitiple_Login");
        lp.getLoginButton().click();
        test.log(Status.PASS, "Login successfully");
    }

    @Then("Verify the homepage title")
    public void verify_the_homepage_title() {
        String actualvalue = hp.getHomePageTitle();
        Assert.assertEquals(actualvalue,PropertyReader.get("HomeTitle"));
        test.log(Status.PASS, "Home Page Title validated");
    }


    @After
    public void quit() {
        closeBrowser();
    }

}