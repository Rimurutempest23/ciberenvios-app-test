package pe.edu.cibertec.ciberenvios.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public final class RegistroPage {
    private RegistroPage() {}
    private static Target id(String id) {
        return Target.the(id).located(AppiumBy.id(id));
    }
    public static final Target DESTINO = id("spn_destino");
    public static final Target OPCION_DESTINO = id("lbl_spinner_opcion");
    public static final Target PESO = id("inp_peso");
    public static final Target EXPRES = id("opc_expres");
    public static final Target CONTINUAR = id("btn_continuar");
    public static final Target DESTINATARIO = id("inp_destinatario");
    public static final Target DNI = id("inp_dni");
    public static final Target CELULAR = id("inp_celular");
    public static final Target DOMICILIO = id("opc_domicilio");
    public static final Target DIRECCION = id("inp_direccion");
    public static final Target CUPON = id("inp_cupon");
    public static final Target APLICAR = id("btn_aplicar");
    public static final Target YAPE = id("opc_yape");
}
