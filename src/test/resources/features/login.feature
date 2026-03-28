Feature: Login

  Scenario: Login exitoso
    Given el usuario está en login
    When ingresa credenciales válidas
    Then debería ver la lista de contactos