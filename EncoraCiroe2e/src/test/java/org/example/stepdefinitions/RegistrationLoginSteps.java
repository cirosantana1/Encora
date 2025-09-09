package org.example.stepdefinitions;


import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import net.serenitybdd.core.Serenity;
import org.example.questions.AuthenticateQuestions;
import org.example.questions.WelcomUserQuestions;
import org.example.task.AuthenticateTask;
import org.example.task.OpenAppTask;
import org.example.task.RegisterTask;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistrationLoginSteps {

    @Given("^The user is in the application$")
    public void theUserIsInTheApplication() {
        theActorCalled("user").wasAbleTo(OpenAppTask.openApp());
        Serenity.takeScreenshot();
    }

    @When("^The user completes the registration process$")
    public void theUserCompletesTheRegistrationProcess() {
        theActorInTheSpotlight().attemptsTo(RegisterTask.registerTask());
        Serenity.takeScreenshot();
    }

    @Then("^The application shows you a welcome$")
    public void theApplicationShowsYouAWelcome() {
        WelcomUserQuestions.welcomUserQuestions().answeredBy(theActorInTheSpotlight());
        Serenity.takeScreenshot();
    }

    @When("^The user authenticates with their new username$")
    public void theUserAuthenticatesWithTheirNewUsername() {
        theActorInTheSpotlight().attemptsTo(AuthenticateTask.authenticateTask());
    }

    @Then("^The application shows you accounts overview$")
    public void theApplicationShowsYouAccountsOverview() {
        AuthenticateQuestions.authenticateQuestions().answeredBy(theActorInTheSpotlight());
        Serenity.takeScreenshot();
    }
}
