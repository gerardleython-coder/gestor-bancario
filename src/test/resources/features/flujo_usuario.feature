Feature: GestiÃ³n de Usuario y Cuenta Bancaria
  Como cliente potencial
  Quiero registrarme y crear una cuenta bancaria
  Para comenzar a utilizar los servicios bancarios

  Scenario: Flujo exitoso de registro y creaciÃ³n de cuenta bancaria
    Given el cliente accede al portal bancario por primera vez
    When completa el formulario de registro con los datos
      | identificacion | 1234567890             |
      | nombre        | Juan PÃ©rez GarcÃ­a       |
      | correo        | juan.perez@correo.com   |
    And el sistema valida y confirma el registro exitoso
    And el cliente inicia sesiÃ³n con sus credenciales
    And solicita la creaciÃ³n de una cuenta bancaria con
      | tipo_cuenta    | Ahorros      |
      | saldo_inicial  | 100000       |
    Then el sistema debe crear la cuenta bancaria exitosamente
    And mostrar el resumen con los detalles de la cuenta creada
    And el cliente debe poder visualizar su nueva cuenta en el dashboard
