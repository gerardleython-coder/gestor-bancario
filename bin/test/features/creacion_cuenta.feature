Feature: HU-005 CreaciÃ³n de Cuenta Bancaria
  Como usuario
  Quiero crear una nueva cuenta bancaria
  Para gestionar mis finanzas personales

  Scenario: CreaciÃ³n exitosa de cuenta bancaria
    Given el usuario estÃ¡ autenticado en el sistema
    When envÃ­a una solicitud POST a "/api/cuentas" con los datos
      | numero_cuenta | saldo_inicial | tipo_cuenta | usuario_propietario |
    Then el sistema debe validar que el nÃºmero de cuenta sea Ãºnico
    And el sistema debe validar que el saldo inicial sea vÃ¡lido
    And la cuenta debe ser creada en la base de datos
    And debe recibir una confirmaciÃ³n de creaciÃ³n exitosa

  Scenario: CreaciÃ³n fallida por nÃºmero de cuenta duplicado
    Given el usuario estÃ¡ autenticado en el sistema
    When envÃ­a una solicitud con un nÃºmero de cuenta que ya existe
    Then debe recibir un mensaje de error por cuenta duplicada
