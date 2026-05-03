package project.steps;

import common.steps.Steps;
import common.steps.World;
import project.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import common.steps.Constants;



public class HomeSteps extends Steps {

    public HomeSteps(World world) {
        super(world);}

        HomePage homePage = new HomePage(world.driver);


        // ============== GIVEN STEPS ==============

        @Given("I navigate to home page.")
        public void iNavigateToHomePage () {
            homePage.navigateToLoginPage(Constants.getUrlByEnv());
        }

        // ============== WHEN STEPS ==============

        @When ("I select Careers option from header.")
        public void iSelectCareersOptionFromHeader() {
            homePage.selectCareersOption();
        }

        @When("I select 2025 Annual Report link")
        public void selectAnualReportLink () {
            homePage.selectAnualReportLink();
        }


            // ============== AND STEPS ==============


            // ============== THEN STEPS ==============



    }






