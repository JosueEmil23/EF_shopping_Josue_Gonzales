package edu.pe.cibertec.shooping.ui;

import groovy.transform.Final;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProfilePage {

    public static final Target TITULO_MI_PERFIL = Target.the("Título Mi Perfil")
            .located(By.xpath("//android.widget.TextView[@text='Mi Perfil']"));

    public static final Target TITULO_INFORMACION_PERSONAL = Target.the("Título Información Personal")
            .located(By.xpath("//android.widget.TextView[@text='Información Personales']"));

    public static final Target TITULO_HISTORIAL_PEDIDOS = Target.the("Título Historial de Pedidos")
            .located(By.xpath("//android.widget.TextView[@text='Historial de Pedidos']"));

    public static final Target LABEL_NOMBRE = Target.the("Etiqueta Nombre")
            .located(By.xpath("//android.widget.TextView[@text='Nombre']"));

    public static final Target LABEL_EMAIL = Target.the("Etiqueta Email")
            .located(By.xpath("//android.widget.TextView[@text='Email']"));

    public static final Target LABEL_TELEFONO = Target.the("Etiqueta Teléfono")
            .located(By.xpath("//android.widget.TextView[@text='Teléfono']"));

    public static final Target LABEL_DIRECCION = Target.the("Etiqueta Dirección")
            .located(By.xpath("//android.widget.TextView[@text='Dirección']"));

    public static final Target NOMBRE_VALUE = Target.the("Valor del Nombre")
            .located(By.xpath("//android.widget.TextView[@text='Juan Pérez']"));

    public static final Target EMAIL_VALUE = Target.the("Valor del Email")
            .located(By.xpath("//android.widget.TextView[@text='user1@test.com']"));

    public static final Target TELEFONO_VALUE = Target.the("Valor del Teléfono")
            .located(By.xpath("//android.widget.TextView[@text='987654321']"));

    public static final Target DIRECCION_VALUE = Target.the("Valor de la Dirección")
            .located(By.xpath("//android.widget.TextView[@text='Dr. Los Olivos 456']"));

    public static Target valorNombre(String nombre) {
        return Target.the("Valor del Nombre: " + nombre)
                .located(By.xpath("//android.widget.TextView[@text='" + nombre + "']"));
    }

    public static Target valorEmail(String email) {
        return Target.the("Valor del Email: " + email)
                .located(By.xpath("//android.widget.TextView[@text='" + email + "']"));
    }

    public static Target valorTelefono(String telefono) {
        return Target.the("Valor del Teléfono: " + telefono)
                .located(By.xpath("//android.widget.TextView[@text='" + telefono + "']"));
    }

    public static Target valorDireccion(String direccion) {
        return Target.the("Valor de la Dirección: " + direccion)
                .located(By.xpath("//android.widget.TextView[@text='" + direccion + "']"));
    }

    public static final Target HISTORIAL_CONTAINER = Target.the("Contenedor del Historial")
            .located(By.xpath("//android.widget.TextView[@text='Historial de Pedidos']/following-sibling::android.widget.View"));

    public static final Target PEDIDO_003 = Target.the("Pedido ORD-2024-003")
            .located(By.xpath("//android.widget.TextView[contains(@text, 'ORD-2024-003')]"));

    public static final Target PEDIDO_002 = Target.the("Pedido ORD-2024-002")
            .located(By.xpath("//android.widget.TextView[contains(@text, 'ORD-2024-002')]"));

    public static final Target PEDIDO_001 = Target.the("Pedido ORD-2024-001")
            .located(By.xpath("//android.widget.TextView[contains(@text, 'ORD-2024-001')]"));

    public static final Target TOTAL_PEDIDO_003 = Target.the("Total pedido ORD-2024-003")
            .located(By.xpath("//android.widget.TextView[contains(@text, 'ORD-2024-003')]/following-sibling::android.widget.TextView[contains(@text, 'Total')]"));

    public static Target pedidoPorId(String idPedido) {
        return Target.the("Pedido: " + idPedido)
                .located(By.xpath("//android.widget.TextView[contains(@text, '" + idPedido + "')]"));
    }

    public static Target totalDePedido(String idPedido) {
        return Target.the("Total del pedido: " + idPedido)
                .located(By.xpath("//android.widget.TextView[contains(@text, '" + idPedido + "')]/following-sibling::android.widget.TextView[contains(@text, 'Total')]"));
    }

    public static final Target BOTON_PERFIL_NAV = Target.the("Botón Perfil navegación")
            .locatedBy("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[6]/android.view.View/android.view.View[4]/android.view.View[1]");

    public static final Target BOTON_CERRAR_SESION = Target.the("Botón Cerrar Sesión")
            .locatedBy("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.widget.Button");

    public static final Target BOTON_CONFIRMAR = Target.the("Boton confirmar cerrar sesion")
            .locatedBy("//android.view.ViewGroup/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.Button");
}
