# Laboratorio1

Integrantes: José Julian Osorio Oliva. Carné 0905 25  7369
Giselle Ortiz Calvillo. Carné 0905 25 14179.


PARTE 1
Análisis del Programa Original
1️.Identificación de Tareas Repetitivas
Al analizar el programa original, observamos que todas las funcionalidades estaban dentro del método main, lo que hacía que el código fuera largo y poco organizado.

Identificamos que las siguientes tareas podían convertirse en métodos independientes:
Agregar estudiante
Mostrar lista de estudiantes
Calcular promedio
Mostrar estudiante con mayor calificación

Dividir estas tareas mejora el programa porque: 
Hace el código más organizado.
Permite que cada método tenga una sola responsabilidad.
Facilita el mantenimiento.
Mejora la legibilidad.

2.Variables Locales vs Globales
Decidimos mantener como variables globales:
static List<String> estudiantes;
static List<Double> calificaciones;
Porque se utilizan en varios métodos del sistema.

Las demás variables como: opcion, suma, promedio, calificacion, scanner las declaramos como locales, ya que solo se utilizan dentro de un método específico.

Reflexionamos que usar muchas variables globales puede generar errores inesperados, ya que cualquier método podría modificar su valor.

PARTE 2
Modularización del Programa
Reestructuramos el programa aplicando modularización.
José Julian Osorio Oliva se encargó de crear el método mostrarMenu() y limpiar la estructura del main.
Giselle Ortiz Calvillo creó los métodos principales:
agregarEstudiante(Scanner scanner)
mostrarEstudiantes()
calcularPromedio()
mostrarMayorCalificacion()
Cada método tiene una sola responsabilidad y todos son llamados desde el método main, con esta reorganización logramos que el código quedara mejor estructurado y fácil de comprender.

PARTE 3
Validaciones y Manejo de Excepciones

Detectamos que el programa podía fallar si el usuario ingresaba texto en lugar de números.
Por ello implementamos:
Uso de try-catch para capturar errores al convertir datos numéricos.
Validación del rango de calificaciones (0 a 100).
Errores que podrían ocurrir:
Ingreso de texto en lugar de número.
Ingreso de calificaciones negativas.
Ingreso de valores mayores a 100.

Las validaciones son importantes porque evitan que el programa se cierre inesperadamente y garantizan la integridad de los datos.

PARTE 4
Preguntas de Reflexión
1️.¿Qué ventajas tiene dividir el código en métodos?

Dividir el código en métodos nos permite que el programa sea más organizado y fácil de entender. También facilita la reutilización de código y el mantenimiento del sistema.

2️. ¿Por qué no es recomendable usar muchas variables globales?

No es recomendable porque pueden modificarse desde cualquier parte del programa, lo que aumenta el riesgo de errores inesperados y dificulta la depuración.

3️.¿Cómo mejora la modularización la legibilidad del código?

La modularización mejora la legibilidad porque separa cada funcionalidad en bloques claros y específicos. Esto permite que el código sea más ordenado y comprensible.

Conclusión del Trabajo en Equipo
Trabajamos en conjunto para analizar, reorganizar y mejorar el programa original. Aplicamos modularización, validaciones y manejo básico de excepciones, logrando un sistema mejor estructurado, seguro y fácil de entender. Consideramos que lo que modificamos cumplen con los objetivos planteados en la actividad.
