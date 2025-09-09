package org.example.task;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.example.ui.HomePage.*;


public class AuthenticateTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        String userName = actor.recall("Name");
        String userPassword = actor.recall("Password");

        actor.attemptsTo(
                Click.on(LINK_LOGOUT));

        System.out.println("SE DESLOGUEO");

        actor.attemptsTo(
                WaitUntil.the(LINK_REGISTER, isVisible()).forNoMoreThan(15).seconds());

        actor.attemptsTo(
                Enter.theValue(userName).into(LOGIN_USER_NAME),
                Enter.theValue(userPassword).into(LOGIN_PASSWORD));
        Serenity.takeScreenshot();

        actor.attemptsTo(Click.on(BTN_LOGIN));

    }


    public static AuthenticateTask authenticateTask(){
        return instrumented (AuthenticateTask.class);
    }
}
