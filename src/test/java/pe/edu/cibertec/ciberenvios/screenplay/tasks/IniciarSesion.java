package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Escribir;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Pulsar;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IniciarSesion implements Task {
    private final String usuario, clave;
    public IniciarSesion(String usuario, String clave) { this.usuario = usuario; this.clave = clave; }
    public static IniciarSesion con(String usuario, String clave) {
        return instrumented(IniciarSesion.class, usuario, clave);
    }
    @Override @Step("{0} inicia sesión en CiberEnvíos")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Escribir.en(LoginPage.USUARIO, usuario), Escribir.en(LoginPage.CLAVE, clave),
            OcultarTeclado.siEstaVisible(), Pulsar.en(LoginPage.INGRESAR));
    }
}
