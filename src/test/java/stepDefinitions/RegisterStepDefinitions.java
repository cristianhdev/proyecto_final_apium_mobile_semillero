package stepDefinitions;

import cucumber.api.java.es.Cuando;
import net.serenitybdd.screenplay.actors.OnStage;
import org.example.Tasks.CreateAccountTask;
import org.example.Tasks.FormRegisterTask;

public class RegisterStepDefinitions {

    @Cuando("^de click en crear cuenta$")
    public void deClickEnCrearCuenta() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateAccountTask.create()
        );
    }

    @Cuando("^completo el formulario$")
    public void completoElFormulario() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                FormRegisterTask.fillFormRegister()
        );
    }
}
