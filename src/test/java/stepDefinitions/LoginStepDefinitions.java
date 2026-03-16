package stepDefinitions;


import cucumber.api.PendingException;
import cucumber.api.java.Before;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Questions.ValidateText;
import org.example.Tasks.ClosePopUpTask;
import org.example.Tasks.FormLoginTask;
import org.example.driver.AppiumAndroidDriver;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.example.UI.HomeUI.LBL_WELLCOME;
import static org.example.UI.LoginUI.Lbl_link_register;
import static org.hamcrest.Matchers.equalTo;


public class LoginStepDefinitions {

    @Before
    public void config(){
        System.out.println("🔥 Ejecutando @Before");
        OnStage.setTheStage(new OnlineCast());

        try {
            OnStage.theActorCalled("Usuario").can(BrowseTheWeb.with(AppiumAndroidDriver.getDriver()));
        } catch (Exception e) {
            System.out.println("❌ Error creando el actor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Dado("^que me encuentro en la app LoginExample$")
    public void queMeEncuentroEnLaAppLoginExample() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ClosePopUpTask.close(),
                WaitUntil.the(Lbl_link_register, isVisible()).forNoMoreThan(10).seconds()
        );
    }

    @Cuando("^ingreso las credenciales de usuario \"([^\"]*)\" y \"([^\"]*)\"$")
    public void ingresoLasCredencialesDeUsuarioY(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                FormLoginTask.fillFormLogin(email,password)
        );
    }

    @Entonces("^visualizo el mensaje \"([^\"]*)\"$")
    public void visualizoElMensaje(String MENSAJE) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ValidateText.withText(LBL_WELLCOME), equalTo(MENSAJE))
        );
    }

}
