package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Escribir;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Pulsar;
import pe.edu.cibertec.ciberenvios.screenplay.ui.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RastrearEnvio implements Task {
    private final String codigo;
    public RastrearEnvio(String codigo) { this.codigo = codigo; }
    public static RastrearEnvio conCodigo(String codigo) { return instrumented(RastrearEnvio.class, codigo); }
    public static RastrearEnvio recibido() { return instrumented(RastrearEnvio.class, ""); }
    @Override @Step("{0} rastrea el envío")
    public <T extends Actor> void performAs(T actor) {
        String buscado = codigo.isEmpty() ? actor.recall(RegistrarEnvio.MEMORIA_CODIGO) : codigo;
        actor.attemptsTo(Escribir.en(InicioPage.CODIGO, buscado), OcultarTeclado.siEstaVisible(),
            Pulsar.en(InicioPage.RASTREAR));
    }
}
