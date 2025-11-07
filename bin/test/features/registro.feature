Feature: HU-001 Registro de Nuevo Usuario
  Como usuario
  Quiero poder registrarme en el sistema
  Para gestionar mis cuentas bancarias

  Scenario: Registro exitoso de nuevo usuario
    Given el usuario esta en la pagina de registro del sistema
    When envia una solicitud POST con los siguientes datos
      | identificacion | nombre completo | correo electronico |
    Then el sistema debe registrar al usuario en la base de datos
    And debe recibir una confirmacion de registro exitoso

  Scenario: Registro fallido por datos invalidos
    Given el usuario esta en la pagina de registro del sistema
    When envia una solicitud POST con datos invalidos o incompletos
    Then debe recibir un mensaje de error por validacion fallida
