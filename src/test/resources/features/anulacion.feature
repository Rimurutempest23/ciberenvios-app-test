@anulacion
Feature: Anulación de envíos
  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Anulación exitosa
    When registra un envío con los siguientes datos
      | destino      | Cusco              |
      | peso         | 2.3                |
      | servicio     | Exprés             |
      | destinatario | Pedro Salas        |
      | dni          | 45678912           |
      | celular      | 987654321          |
      | entrega      | Entrega a domicilio |
      | direccion    | Av. El Sol 315     |
      | cupon        | ENVIO10            |
      | pago         | Yape               |
    And rastrea el envío con el código recibido
    Then el envío debería estar "Registrado"
    When solicita anular y acepta la confirmación
    Then el envío debería estar "Anulado"

  Scenario Outline: Envíos que no se pueden anular
    When rastrea el envío "<codigo>"
    Then el envío debería estar "<estado>"
    When solicita anular un envío no registrado
    Then debería ver el mensaje de anulación "<mensaje>"
    And el envío debería estar "<estado>"

    Examples:
      | codigo     | estado     | mensaje                                      |
      | ENV-204518 | En camino  | Solo se puede anular un envío registrado     |
      | ENV-198342 | Entregado  | Solo se puede anular un envío registrado     |
      | ENV-201877 | Anulado    | El envío ya está anulado                      |
