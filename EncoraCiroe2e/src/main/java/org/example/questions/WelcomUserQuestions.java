package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static org.example.ui.HomePage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class WelcomUserQuestions implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(WELCOME, isVisible()).forNoMoreThan(15).seconds());

        String messageWelcome = LBL_ACCOUNT_CREATE.resolveFor(actor).getText();

        if(messageWelcome.equals("Your account was created successfully. You are now logged in.")){
            return true;
        }else {
            throw new AssertionError(" ----- Register Error ----- ");
        }
    }

    public static WelcomUserQuestions welcomUserQuestions(){
        return new WelcomUserQuestions();
    }
}
