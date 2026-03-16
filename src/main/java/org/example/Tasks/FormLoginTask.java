package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static org.example.UI.LoginUI.*;

public class FormLoginTask implements Task {

    private String email;
    private String password;

    public FormLoginTask(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(this.email).into(InputEmailLogin),
                Enter.theValue(this.password).into(InputPasswordLogin),
                Click.on(BtnLogin)
        );
    }

    public static FormLoginTask fillFormLogin(String email,String password){
        return instrumented(FormLoginTask.class,email,password);
    }
}
