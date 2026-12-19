@login
Feature: Inicio de sesión en CiberEnvíos

  Scenario: Ingreso exitoso
    Given que Ana está en el login de CiberEnvíos
    When inicia sesión con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validar las credenciales
    Given que Ana está en el login de CiberEnvíos
    When inicia sesión con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el error de login "<campo>" con el mensaje "<mensaje>"
    And debería permanecer en el login

    Examples:
      | usuario | clave       | campo   | mensaje                       |
      |         | Cibertec123 | usuario | El usuario es obligatorio     |
      | ana     |             | clave   | La contraseña es obligatoria  |
      | ana     | incorrecta  | acceso  | Credenciales inválidas         |
