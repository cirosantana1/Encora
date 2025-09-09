package org.example.task;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.utilities.DataGenerator;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.example.ui.HomePage.*;


public class RegisterTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        String name = DataGenerator.getRandomFirstName();
        actor.remember("Name", name);
        String password = DataGenerator.generatePassword();
        actor.remember("Password", password);

        actor.attemptsTo(
                Click.on(LINK_REGISTER));
        Serenity.takeScreenshot();

        actor.attemptsTo(
                WaitUntil.the(CUSTOMER_FORM, isVisible()).forNoMoreThan(15).seconds());
        actor.attemptsTo(
                Enter.theValue(name).into(FIRST_NAME),
                Enter.theValue(DataGenerator.getRandomLastName()).into(LAST_NAME),
                Enter.theValue(DataGenerator.getRandomStreetAddress()).into(ADDRESS),
                Enter.theValue(DataGenerator.getRandomCity()).into(CITY),
                Enter.theValue(DataGenerator.getRandomState()).into(STATE),
                Enter.theValue(DataGenerator.getRandomZipCode()).into(ZIP_CODE),
                Enter.theValue(DataGenerator.getRandomPhoneNumber()).into(PHONE_NUMBER),
                Enter.theValue(DataGenerator.getRandomSSN()).into(SNN));
        actor.attemptsTo(
                Scroll.to(BTN_REGISTER),
                Enter.theValue(name).into(USER_NAME),
                Enter.theValue(password).into(PASSWORD),
                Enter.theValue(password).into(REPEATED_PASSWORD),
                Click.on(BTN_REGISTER));
    }


    public static RegisterTask registerTask(){
        return instrumented (RegisterTask.class);
    }
}
