package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;


import static net.serenitybdd.screenplay.Tasks.instrumented;
import static org.example.UI.RegisterUI.*;

public class FormRegisterTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue("Prueba").into(InputName),
                Enter.theValue("Calle 21 prueba").into(InputAddress),
                Enter.theValue("pruebas@prubas.com").into(InputEmail),
                Enter.theValue("310010101").into(InputMobileNumber),
                Enter.theValue("$%&/()").into(InputPassword),
                Enter.theValue("$%&/()").into(InputRePassword),
                Click.on(BtnSubmitAccount)
        );
    }

    public static FormRegisterTask fillFormRegister(){
        return instrumented(FormRegisterTask.class);
    }
}
