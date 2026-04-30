package edu.pe.cibertec.shooping.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CatalogPage {

    public static final Target MAIN_TITLE = Target.the("Título del catálogo")
            .located(By.id("edu.pe.cibertec.shooping_cart_appium_demo:id/tvTitle"));

    public static final Target SEARCH_INPUT = Target.the("Opcion de busqueda")
            .locatedBy("//android.widget.EditText");

    public static final Target CATEGORY_OPTION = Target.the("Opcion de categoria")
            .locatedBy("//android.widget.TextView[@text='{0}']");

    public static final Target CATEGORY_CHECKBOX = Target.the("Opcion de categoria")
            .locatedBy("//android.widget.TextView[@text='{0}']/..//android.widget.CheckBox");

    public static final  Target PRODUCT_NAME = Target.the("Nombre del producto")
            .locatedBy("//android.widget.TextView[@text='{0}']");

    public static final  Target PRODUCT_PRICE = Target.the("Precio del producto")
            .locatedBy("//android.widget.TextView[contains(@text, 'S/.') and @text='{0}']");

    public static final Target ADD_TO_CART_BUTTON = Target.the("Botón agregar al carrito")
            .locatedBy("(//androidx.compose.ui.platform.ComposeView//android.view.View[4]//android.widget.Button)[1]");

    public static final Target CART_ICON = Target.the("Ícono del carrito")
            .locatedBy("//*[contains(@text, 'Carrito') or contains(@text, 'cart') or contains(@text, 'Cart')]");
}
