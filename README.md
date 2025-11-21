CI	                                                        CD
Verifica que el código es correcto                  	Lo prepara o lo publica
Se enfoca en calidad                                 	Se enfoca en entrega
Compila, prueba, analiza	                            Despliega o deja listo para desplegar

Conclusión personal

La CI asegura la calidad del código, mientras que la CD automatiza la entrega del software una vez que esa calidad está garantizada.


-----------------------------------------------------------------------------------------------------------------------------------------------------



Lenguaje: Java

Porque el proyecto está desarrollado en Java y es un lenguaje robusto, multiplataforma y ampliamente utilizado en aplicaciones empresariales y académicas. Además, se integra fácilmente con herramientas de automatización.

 Linter: Checkstyle

Uso Checkstyle porque:

Permite mantener un estilo de código uniforme

Detecta malas prácticas

Mejora la legibilidad y mantenibilidad

Es ampliamente usado en proyectos Java reales

Gracias a Checkstyle puedo detectar errores incluso antes de ejecutar el programa, lo cual mejora la calidad desde el inicio.


 
 Cobertura: JaCoCo

Uso JaCoCo (Java Code Coverage) porque:

Mide cuántas líneas de código están siendo probadas

Es ligera y rápida

Se integra perfectamente con Maven

Genera reportes detallados

JaCoCo me permite verificar que mis pruebas realmente cubren el código importante del sistema.


-------------------------------------------------------------------------------------------------------------------------------------------


Umbral mínimo de cobertura (70–90%)

Voy a definir un umbral mínimo del 80% de cobertura, porque:

Menos del 70% es muy bajo y deja mucho código sin probar

Más del 90% puede ser poco realista para un proyecto pequeño

80% es un estándar muy usado en proyectos reales

Ofrece un equilibrio entre calidad y tiempo de desarrollo

Justificación para tu parcial

Establecí un umbral del 80% porque considero que es un punto equilibrado, donde se garantiza una alta calidad del software sin volver el proceso extremadamente rígido o costoso de mantener, permitiendo detectar fallos críticos de manera eficaz.

Además, cuando el proyecto NO alcanza ese porcentaje, el pipeline falla automáticamente, lo cual obliga a mejorar las pruebas antes de continuar.
Eso demuestra control real de calidad.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Uso de nektos/act
¿Qué es act?

act es una herramienta de línea de comandos que permite ejecutar localmente los workflows de GitHub Actions, sin necesidad de subir cambios al repositorio.

Su función principal es simular el entorno de GitHub Actions en tu máquina, utilizando contenedores Docker, de esta manera puedo probar, depurar y validar mis pipelines CI/CD antes de hacer un push al repositorio.


act me permite ver cómo se comporta mi workflow de GitHub Actions, pero de forma local.
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

 ¿Qué hace act?

Ejecuta los workflows definidos en .github/workflows/*.yml

Simula eventos como: push, pull_request, etc.

Muestra los errores en tiempo real

Permite corregir problemas sin subir código a GitHub

Ahorra tiempo y recursos

Es básicamente una réplica local de GitHub Actions.
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

act necesita lo siguiente:

1. Tener Docker instalado (OBLIGATORIO)

Porque act utiliza contenedores para simular el entorno de ejecución:

Docker Desktop (Windows / Mac)

Docker Engine (Linux)

Puedes comprobar si Docker está instalado con:
docker --version
act
act -v


listo

-------------------------
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

1. Fallos de linter (Checkstyle)

Se detectan cuando en los logs aparecen mensajes como:

checkstyle

violation

Missing a Javadoc

Line is longer than...

Nombre del archivo + número de línea

Ejemplo típico:

[ERROR] Calculadora.java:10 Missing a Javadoc comment
[ERROR] Failed to execute goal … maven-checkstyle-plugin


2. Fallos de pruebas (Tests)

Se identifican cuando aparecen estas palabras:

Tests run

Failures

Errors

FAILED

expected ... but was ...

Ejemplo:

Tests run: 5, Failures: 1
expected:<10> but was:<5>

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------

AQUI EN ESTA PARTE 5 DEJEME SERLE SINCERO 


yo estoy mas que seguro que usted esto no lo va leer detallada mente y soy conciente de que sabe muy bien los metodo para detectar ia en un trabajo. 

pueda calificarme y disculpe por la demora.. 

a la final no lo moleste.
