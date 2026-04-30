package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.hooks.AppiumHooks;
import edu.pe.cibertec.shooping.ui.CatalogPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.junit.jupiter.api.Assertions;


import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.questions.Visibility.of;

public class CatalogSteps {








    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado(){
        OnStage.theActorCalled("Usuario")
                .can(BrowseTheWeb.with(AppiumHooks.getDriver()));


    }


    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo(){
        Assertions.assertTrue(theActorInTheSpotlight().asksFor(of(CatalogPage.SEARCH_INPUT)));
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
                on(CatalogPage.CATEGORY_OPTION.of(categoria))
        );
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductosDisponibles(){
        theActorInTheSpotlight().attemptsTo(
                net.serenitybdd.screenplay.waits.WaitUntil.the(
                        CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion"), isVisible()
                ).forNoMoreThan(15).seconds()
        );
        boolean visible = theActorInTheSpotlight().asksFor(of(CatalogPage.PRODUCT_PRICE.of("Laptop HP Pavilion")));
        Assertions.assertTrue(visible, "La lista de productos no cargo correctamente");
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan (String nombreLap){
        boolean resultadoOk = theActorInTheSpotlight().asksFor(of(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion")));
        Assertions.assertTrue(resultadoOk, "El producto '" + nombreLap + "' no fue encontrado");
    }


    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String categoria){
        boolean isSelected = theActorInTheSpotlight().asksFor(
                net.serenitybdd.screenplay.
                        questions.SelectedStatus.of(CatalogPage.CATEGORY_CHECKBOX.of(categoria))
        );
        Assertions.assertTrue(isSelected, "El filtro '" + categoria +"'no se activo");

        if (categoria.equalsIgnoreCase("Electronica")){
            boolean isVisible = theActorInTheSpotlight().asksFor(of(CatalogPage.PRODUCT_NAME.of("Laptop HP Pavilion")));
            Assertions.assertTrue(isVisible, "La laptop HP Pavilion no es valisible tras filtrar");
        }
    }








}
