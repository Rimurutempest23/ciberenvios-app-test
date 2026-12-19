package pe.edu.cibertec.ciberenvios.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public final class ConstanciaPage {
    private ConstanciaPage() {}
    private static Target id(String id) {
        return Target.the(id).located(AppiumBy.id(id));
    }
    public static final Target CODIGO = id("lbl_codigo");
    public static final Target MONTO = id("lbl_monto");
    public static final Target INICIO = id("btn_ir_inicio");
}
