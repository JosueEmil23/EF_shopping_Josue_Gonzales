package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.LoginScreen;
import edu.pe.cibertec.shooping.ui.ProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.junit.jupiter.api.Assertions;

import static net.serenitybdd.screenplay.questions.Visibility.of;


import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LogoutSteps {

/*
    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado() {
        OnStage.theActorCalled("Usuario");
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.EMAIL_FIELD, isVisible())
                        .forNoMoreThan(15).seconds(),
                Login.withCredentials("user1@test.com", "password1"),
                WaitUntil.the(ProfilePage.BOTON_PERFIL_NAV, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
*/

    @When("hace clic en el menu de usuario")
    public void haceClicEnElMenuDeUsuario(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ProfilePage.BOTON_PERFIL_NAV, isVisible())
                        .forNoMoreThan(15).seconds(),
                Click.on(ProfilePage.BOTON_PERFIL_NAV)
        );
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion(){
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(ProfilePage.BOTON_CERRAR_SESION, isVisible())
                            .forNoMoreThan(15).seconds(),
                    Click.on(ProfilePage.BOTON_CERRAR_SESION)
            );
            theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ProfilePage.BOTON_CONFIRMAR, isVisible())
                        .forNoMoreThan(15).seconds(),
                Click.on(ProfilePage.BOTON_CONFIRMAR)
        );
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.EMAIL_FIELD, isVisible())
                        .forNoMoreThan(15).seconds()
        );
        boolean visible = theActorInTheSpotlight().asksFor(of(LoginScreen.EMAIL_FIELD));
        Assertions.assertTrue(visible, "No regresó a la pantalla de login");
    }


}
