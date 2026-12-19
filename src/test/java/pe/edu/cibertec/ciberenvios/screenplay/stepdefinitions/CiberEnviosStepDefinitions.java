package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import java.util.Map;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Envios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.*;
import pe.edu.cibertec.ciberenvios.screenplay.ui.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class CiberEnviosStepDefinitions {
    @Given("que Ana está en el login de CiberEnvíos")
    public void enLogin() {
        theActorCalled("Ana").attemptsTo(AbrirCiberEnvios.enElLogin());
    }

    @Given("que Ana ingresó a CiberEnvíos")
    public void ingresoAna() {
        theActorCalled("Ana").attemptsTo(AbrirCiberEnvios.enElLogin(),
            IniciarSesion.con("ana", "Cibertec123"));
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(InicioPage.SALUDO))
            .isEqualTo("Hola, Ana Flores"));
    }

    @When("inicia sesión con el usuario {string} y la contraseña {string}")
    public void iniciarSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.con(usuario, clave));
    }

    @Then("debería ver el saludo {string}")
    public void saludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(InicioPage.SALUDO)).isEqualTo(saludo));
    }

    @Then("debería ver el error de login {string} con el mensaje {string}")
    public void errorLogin(String campo, String mensaje) {
        var objetivo = switch (campo) {
            case "usuario" -> LoginPage.ERROR_USUARIO;
            case "clave" -> LoginPage.ERROR_CLAVE;
            case "acceso" -> LoginPage.ERROR_LOGIN;
            default -> throw new IllegalArgumentException("Campo desconocido: " + campo);
        };
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(objetivo)).isEqualTo(mensaje));
    }

    @Then("debería permanecer en el login")
    public void permanecerEnLogin() {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(LoginPage.TITULO))
            .isEqualTo("Ingresa a tu cuenta"));
    }

    @When("registra un envío con los siguientes datos")
    public void registrar(Map<String, String> datos) {
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void constancia(String monto) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(ConstanciaPage.MONTO)).isEqualTo(monto));
    }

    @When("rastrea el envío con el código recibido")
    public void rastrearRecibido() {
        theActorInTheSpotlight().attemptsTo(
            pe.edu.cibertec.ciberenvios.screenplay.interactions.Pulsar.en(ConstanciaPage.INICIO),
            RastrearEnvio.recibido());
    }

    @When("rastrea el envío {string}")
    public void rastrear(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void estado(String estado) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(DetallePage.ESTADO)).isEqualTo(estado));
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void codigoDetalle() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.MEMORIA_CODIGO);
        actor.attemptsTo(Ensure.that(Envios.codigoDetalle()).isEqualTo(codigo));
    }

    @Then("debería ver el mapa de la ruta")
    public void mapa() {
        theActorInTheSpotlight().attemptsTo(
            pe.edu.cibertec.ciberenvios.screenplay.interactions.AsegurarVisible.en(DetallePage.MAPA),
            Ensure.that(Envios.mapaVisible()).isTrue());
    }

    @When("solicita anular y acepta la confirmación")
    public void anular() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.solicitar(true));
    }

    @When("solicita anular un envío no registrado")
    public void anularNoRegistrado() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.solicitar(false));
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void mensajeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(Envios.texto(DetallePage.ERROR)).isEqualTo(mensaje));
    }
}
