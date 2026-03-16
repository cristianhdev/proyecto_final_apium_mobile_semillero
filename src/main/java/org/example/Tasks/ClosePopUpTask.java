package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.example.UI.HomeUI.BTN_ALET_OK;

public class ClosePopUpTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BTN_ALET_OK,isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BTN_ALET_OK)
        );
    }

    public static ClosePopUpTask close(){
        return instrumented(ClosePopUpTask.class);
    }
}
