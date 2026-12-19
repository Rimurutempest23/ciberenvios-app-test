package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import java.util.Map;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Escribir;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Pulsar;
import pe.edu.cibertec.ciberenvios.screenplay.ui.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarEnvio implements Task {
    public static final String MEMORIA_CODIGO = "codigo del envío";
    private final Map<String, String> datos;
    public RegistrarEnvio(Map<String, String> datos) { this.datos = datos; }
    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }
    @Override @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Pulsar.en(InicioPage.ENVIAR), Pulsar.en(RegistroPage.DESTINO),
            Pulsar.en(Opciones.destino(datos.get("destino"))),
            Escribir.en(RegistroPage.PESO, datos.get("peso")));
        if ("Exprés".equals(datos.get("servicio"))) actor.attemptsTo(Pulsar.en(RegistroPage.EXPRES));
        actor.attemptsTo(OcultarTeclado.siEstaVisible(), Pulsar.en(RegistroPage.CONTINUAR),
            Escribir.en(RegistroPage.DESTINATARIO, datos.get("destinatario")),
            Escribir.en(RegistroPage.DNI, datos.get("dni")),
            Escribir.en(RegistroPage.CELULAR, datos.get("celular")));
        if ("Entrega a domicilio".equals(datos.get("entrega"))) {
            actor.attemptsTo(Pulsar.en(RegistroPage.DOMICILIO),
                Escribir.en(RegistroPage.DIRECCION, datos.get("direccion")));
        }
        actor.attemptsTo(OcultarTeclado.siEstaVisible(), Pulsar.en(RegistroPage.CONTINUAR));
        if (!datos.getOrDefault("cupon", "").isEmpty()) {
            actor.attemptsTo(Escribir.en(RegistroPage.CUPON, datos.get("cupon")),
                OcultarTeclado.siEstaVisible(), Pulsar.en(RegistroPage.APLICAR));
        }
        if ("Yape".equals(datos.get("pago"))) actor.attemptsTo(Pulsar.en(RegistroPage.YAPE));
        actor.attemptsTo(Pulsar.en(RegistroPage.CONTINUAR), Pulsar.en(Opciones.ACEPTAR));
        actor.remember(MEMORIA_CODIGO, actor.asksFor(Text.of(ConstanciaPage.CODIGO)));
    }
}
