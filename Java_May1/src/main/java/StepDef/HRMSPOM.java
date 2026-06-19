//package StepDef;
//
//import io.cucumber.java.en.*;
//import junit.framework.Assert;
//import POM.LoginPage;
//import hooks.Hooks;
//
//public class HRMSPOM {
//
//    LoginPage loginPage;
//
//    @Given("User is on HRMSLogin page")
//    public void user_is_on_hrmslogin_page() {
//
//        System.out.println("Website is opened using Hook");
//        loginPage = new LoginPage(Hooks.driver);
//    }
//
//    @When("User enters username as {string} and {string}")
//    public void user_enters_username_and_password(String uname, String pwd) {
//
//        loginPage.enterUsername(uname);
//        loginPage.enterPassword(pwd);
//        loginPage.clickLogin();
//    }
//
//    @Then("user login is {string}")
//    public void verify_login(String result) throws InterruptedException {
//
//        Thread.sleep(4000);
//        String expectedURL = "dashboard";
//
//        if (Hooks.driver.getCurrentUrl().contains(expectedURL)) {
//            System.out.println(result + ": Credentials are valid..");
//        }
//        else {
//        	Assert.fail("Login failed");
//        }
//        }
//    }