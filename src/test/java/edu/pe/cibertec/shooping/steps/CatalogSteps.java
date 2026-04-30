package edu.pe.cibertec.shooping.steps;


import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.CatalogPage;
import edu.pe.cibertec.shooping.ui.LoginScreen;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.junit.jupiter.api.Assertions;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.questions.Visibility.of;

import io.appium.java_client.android.AndroidDriver;



public class CatalogSteps {




    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado(){
            OnStage.theActorCalled("Usuario");
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(LoginScreen.EMAIL_FIELD, isVisible())
                            .forNoMoreThan(15).seconds(),
                    Login.withCredentials("user1@test.com", "password1"),
                    WaitUntil.the(CatalogPage.SEARCH_INPUT, isVisible())
                            .forNoMoreThan(15).seconds()
            );
    }


    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo(){

        OnStage.theActorCalled("Usuario");
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginScreen.EMAIL_FIELD, isVisible())
                        .forNoMoreThan(15).seconds(),
                Login.withCredentials("user1@test.com", "password1"),
                WaitUntil.the(CatalogPage.SEARCH_INPUT, isVisible())
                        .forNoMoreThan(15).seconds()
        );
        Assertions.assertTrue(
                theActorInTheSpotlight().asksFor(of(CatalogPage.SEARCH_INPUT))
        );
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogoDeProductos(){
        theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.waits.WaitUntil.the(CatalogPage.SEARCH_INPUT, isVisible())
        );
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String nombre){
        theActorInTheSpotlight().attemptsTo(
                Enter.theValue(nombre).into(CatalogPage.SEARCH_INPUT)
        );
    }

    @When("selecciona la categoria {string}")
    public void seleccionaLaCategoria(String categoria){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CatalogPage.CATEGORY_OPTION.of(categoria), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CatalogPage.CATEGORY_OPTION.of(categoria))
        );

    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles(){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion"), isVisible())
                        .forNoMoreThan(15).seconds()
        );
        boolean visible = theActorInTheSpotlight().asksFor(
                of(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion"))
        );
        Assertions.assertTrue(visible, "La lista de productos no cargo correctamente");
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan (String nombreLap){
        boolean resultadoOk = theActorInTheSpotlight().asksFor(of(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion")));
        Assertions.assertTrue(resultadoOk, "El producto '" + nombreLap + "' no fue encontrado");
    }


    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String categoria){
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CatalogPage.CATEGORY_CHECKBOX.of(categoria), isVisible())
                        .forNoMoreThan(20).seconds()
        );


        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }

        if (categoria.toLowerCase().contains("electrónica")) {
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion"), isVisible())
                            .forNoMoreThan(20).seconds()
            );

            boolean isVisible = theActorInTheSpotlight().asksFor(
                    Visibility.of(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion"))
            );
            Assertions.assertTrue(isVisible, "La Laptop HP no apareció tras filtrar por Electrónica");
        }
    }








}
