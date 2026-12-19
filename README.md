# CiberEnvíos — Examen final de Pruebas de Software

Proyecto base de CiberTEC ampliado con escenarios Cucumber, Serenity BDD Screenplay y Appium. El plan de rendimiento se encuentra en `rendimiento/`.

## Escenarios

| Etiqueta | Alcance |
| --- | --- |
| `@inicio` | Apertura de la aplicación y título del login |
| `@login` | Ingreso correcto y tres validaciones del login |
| `@envios` | Registro a domicilio, constancia, rastreo, estado y mapa |
| `@anulacion` | Anulación de un envío registrado y tres estados que impiden anular |

El código del envío nuevo se guarda en la memoria del actor y se reutiliza al rastrear. Las acciones están en `tasks` e `interactions`, las lecturas en `questions` y los localizadores en `ui`. Los pasos delegan en Screenplay.

## Ejecución móvil

Se necesita JDK 21, Maven, Node.js compatible con Appium 3, Android SDK con platform-tools y build-tools, Appium 3 con UiAutomator2 y un dispositivo Android 8 o superior. El APK de prueba se incluye en `src/test/resources/apps/`.

Instala Appium y el driver compatible si aún no están disponibles:

```powershell
npm install -g appium@3
appium driver install --source=npm appium-uiautomator2-driver@6.9.3
adb devices
```

Si el identificador del dispositivo es diferente de `emulator-5554`, ajusta `deviceName` en `src/test/resources/serenity.conf`. Inicia el servidor en una terminal.

```powershell
appium --address 127.0.0.1
```

En otra terminal, desde la raíz del proyecto, ejecuta las etiquetas por separado.

```powershell
mvn clean verify "-Dcucumber.filter.tags=@inicio"
mvn clean verify "-Dcucumber.filter.tags=@login"
mvn clean verify "-Dcucumber.filter.tags=@envios"
mvn clean verify "-Dcucumber.filter.tags=@anulacion"
```

Para comprobar la repetibilidad, ejecuta cada etiqueta dos veces sin cambiar el código. También puedes ejecutar todo con `mvn clean verify`. Los reportes de Serenity se generan en `target/site/serenity/index.html`.

La configuración usa `noReset=false` y cierra el driver al terminar cada escenario para iniciar una sesión nueva con los datos de prueba de la app. El mapa puede requerir conexión a Internet.

## Rendimiento

En `rendimiento/` se incluyen el plan `quickpizza.jmx`, los resultados reales `resultados.jtl`, el resumen `resultados.txt` y `summary-report.png`. La imagen se generó con el componente Summary Report de JMeter a partir del JTL de esta ejecución.

El plan usa 10 usuarios, ramp-up de 10 segundos y 5 repeticiones. Consulta únicamente `GET https://quickpizza.grafana.com/api/quotes` y verifica el código 200.

Para repetir la prueba con JMeter, usa un nombre de resultados nuevo.

```powershell
jmeter -n -t rendimiento/quickpizza.jmx -l rendimiento/nueva-ejecucion.jtl
```

En la interfaz de JMeter, abre el plan, selecciona Summary Report y carga el archivo JTL para revisar las métricas.

## Estado de verificación

El proyecto compiló con JDK 21 y se ejecutó con Appium en el emulador Pixel 5, Android 15. Se ejecutaron las etiquetas por separado y luego la suite completa sin cambios de código.

| Etiqueta | Escenarios aprobados por ejecución |
| --- | --- |
| `@inicio` | 1 |
| `@login` | 4 |
| `@envios` | 1 |
| `@anulacion` | 4 |

La segunda ejecución completa terminó con 10 escenarios aprobados y 0 fallos.

La prueba JMeter produjo 50 peticiones, un promedio de 199.34 ms y 0.00 % de error.
