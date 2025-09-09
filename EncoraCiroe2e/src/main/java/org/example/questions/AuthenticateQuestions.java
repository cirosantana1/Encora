package org.example.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static org.example.ui.HomePage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AuthenticateQuestions implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(OVERVIEW, isVisible()).forNoMoreThan(15).seconds());

        return OVERVIEW.resolveFor(actor).isPresent();

    }

    public static AuthenticateQuestions authenticateQuestions(){
        return new AuthenticateQuestions();
    }
}
