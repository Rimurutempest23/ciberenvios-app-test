package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Pulsar;
import pe.edu.cibertec.ciberenvios.screenplay.ui.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AnularEnvio implements Task {
    private final boolean confirmar;
    public AnularEnvio(boolean confirmar) { this.confirmar = confirmar; }
    public static AnularEnvio solicitar(boolean confirmar) { return instrumented(AnularEnvio.class, confirmar); }
    @Override @Step("{0} solicita anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Pulsar.en(DetallePage.ANULAR));
        if (confirmar) actor.attemptsTo(Pulsar.en(Opciones.ACEPTAR));
    }
}
