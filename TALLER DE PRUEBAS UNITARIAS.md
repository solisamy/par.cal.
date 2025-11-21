**Introducción**



En el desarrollo de este mini software, implementé una calculadora básica en Java con operaciones simples como suma, resta, multiplicación y división. Posteriormente, apliqué pruebas unitarias utilizando JUnit 5 para validar el correcto funcionamiento de cada método.



El objetivo principal fue poner en práctica buenas prácticas de pruebas, asegurando que cada caso fuera independiente, descriptivo y que incluyera tanto escenarios correctos como de error.









**Desarrollo del Software**



El proyecto fue creado como una aplicación Java utilizando Maven para la gestión de dependencias.

La clase principal Calculadora contenía métodos básicos:



sumar(int a, int b)



restar(int a, int b)



multiplicar(int a, int b)



dividir(int a, int b) (con manejo de error al dividir por cero)





Para validar el correcto funcionamiento, se implementaron pruebas con JUnit 5, las cuales ejecuté de manera aislada para cada operación.



Casos de Prueba y Buenas Prácticas









**1. Independencia de pruebas**



Cada método de prueba fue diseñado para ejecutarse sin depender de los demás. Por ejemplo, la prueba de la suma no requería que antes se ejecutara la de resta. Esto garantizó que, si un método fallaba, no afectara a los otros.



**Ejemplo aplicado:**



testSumar() → Se ejecutó aislada y validó la suma correctamente.



testDividirPorCero() → Fallaba si no se manejaba la excepción, pero no afectó a otras pruebas.







**2. Nombres descriptivos**



Los nombres de las pruebas se escribieron de manera clara para saber exactamente qué se estaba verificando.



Ejemplos de nombres:



testSumar\_DosNumeros\_Positive()



testDividirPorCero\_DebeLanzarExcepcion()



De esta manera, al ver los resultados de JUnit, era evidente qué estaba validando cada caso.







**3. Casos esperados y escenarios de error**



No me limité solo a validar los casos correctos, también probé situaciones de error o excepciones.



Ejemplos aplicados:



Escenario esperado: assertEquals(5, calculadora.sumar(2, 3)) validó que la suma funcionara.



Escenario de error: assertThrows(ArithmeticException.class, () -> calculadora.dividir(10, 0)) validó que la división por cero lanzara excepción.



Esto permitió garantizar que la calculadora no solo funciona en condiciones normales, sino que también maneja errores correctamente.









**4. Código de pruebas limpio y legible**



Al escribir las pruebas, utilicé un código simple y con asserts claros para mejorar la legibilidad.

Por ejemplo:



@Test

void testRestar\_DosNumeros() {

    assertEquals(2, calculadora.restar(5, 3));

}





Esto permitió que cualquier persona que leyera el código entendiera rápidamente qué se estaba validando.







Gracias a este ejercicio, logré implementar una pequeña calculadora en Java y aplicar buenas prácticas de pruebas unitarias.

Puedo destacar que:



Cada prueba fue independiente.



Los nombres fueron claros y descriptivos.



Probé tanto escenarios esperados como situaciones de error.



El código fue mantenido limpio y entendible.



-----------------------------------------------------------------------------------------



**Introducción**



En el desarrollo de este mini software, implementé un módulo de gestión de usuarios en Java, que incluye operaciones como registro, inicio de sesión y validación de credenciales. Posteriormente, apliqué pruebas unitarias utilizando JUnit 5 para asegurar el correcto funcionamiento de cada método.



El objetivo principal fue poner en práctica buenas prácticas de pruebas, asegurando que cada caso fuera independiente, descriptivo y que incluyera tanto escenarios correctos como de error, como intentos de login con contraseñas incorrectas o usuarios inexistentes.









**Desarrollo del Software**



El proyecto fue creado como una aplicación Java utilizando Maven para la gestión de dependencias.

La clase principal UsuarioService contenía métodos como:



registrarUsuario(String usuario, String password)



login(String usuario, String password)



validarUsuario(String usuario)



Para validar el correcto funcionamiento, se implementaron pruebas con JUnit 5, ejecutadas de manera aislada para cada operación.











Casos de Prueba y Buenas Prácticas

**1. Independencia de pruebas**



Cada método de prueba fue diseñado para ejecutarse sin depender de los demás. Por ejemplo, la prueba de registro no necesitaba que antes se ejecutara la de login. Esto garantizó que, si un método fallaba, no afectara a los otros.



Ejemplo aplicado:



testRegistrarUsuario\_Correcto() → Validó que un nuevo usuario se registrara correctamente.



testLogin\_UsuarioInexistente() → Verificó que iniciar sesión con un usuario no registrado lanzara excepción, sin afectar otras pruebas.







**2. Nombres descriptivos**



Los nombres de las pruebas se escribieron de manera clara para saber exactamente qué se estaba verificando.



Ejemplos de nombres:



testRegistrarUsuario\_UsuarioValido()



testLogin\_ContraseñaIncorrecta\_DebeFallar()



De esta manera, al ver los resultados de JUnit, era evidente qué escenario se estaba validando.











**3. Casos esperados y escenarios de error**



Se validaron tanto escenarios correctos como situaciones de error o excepciones.



Escenario esperado:



assertTrue(usuarioService.login("juan", "1234"));





Validó que un usuario registrado pudiera iniciar sesión correctamente.



Escenario de error:



assertThrows(IllegalArgumentException.class, () -> usuarioService.login("ana", "0000"));





Validó que intentar iniciar sesión con credenciales incorrectas lanzara excepción.



Esto permitió garantizar que el módulo de usuarios no solo funciona en condiciones normales, sino que también maneja errores adecuadamente.









**4. Código de pruebas limpio y legible**



Al escribir las pruebas, se mantuvo un código claro, con asserts concisos para mejorar la legibilidad.



Ejemplo:



@Test

void testRegistrarUsuario\_UsuarioValido() {

&nbsp;   assertDoesNotThrow(() -> usuarioService.registrarUsuario("maria", "abcd"));

}





Esto permitió que cualquier persona que leyera el código entendiera rápidamente qué se estaba validando.







**Conclusión**



Gracias a este ejercicio, logré implementar un módulo de gestión de usuarios en Java y aplicar buenas prácticas de pruebas unitarias. Se destacan los siguientes puntos:



Cada prueba fue independiente.



Los nombres fueron claros y descriptivos.



Se probaron tanto escenarios correctos como situaciones de error.



El código fue mantenido limpio y entendible.



