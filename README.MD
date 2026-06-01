# Eventos en SPRING

El sistema de eventos de Spring Boot esta integrado en el contexto de la aplicacion,
lo que permite que los componentes interactuen de forma desacoplada mediante eventos y 
oyentes.

El sistema se basa en tres componentes principales:

* `ApplicationEventPublisher`
* `ApplicationListener`
* `ApplicationEvent`

El sistema de eventos de Spring Boot funciona mediante un patron de publicacion-suscripcion:

* **Publicacion de eventos:** los componentes activan eventos mediante la interfaz `ApplicationEventPublisher`.
Cuando se publica un evento, este se propaga al contexto de la aplicacion.
*  **Consumo de eventos:** los oyentes registrados en el contexto de la aplicacion responden
a los eventos publicados que coinciden con sus criterios. Estas respuestas pueden implicar
la ejecucion de logica de negocio, la actualizacion del estado o la realizacion de otras tareas.
* **Coincidencia de tipos:** el envio de eventos se basa en tipos. Los oyentes reaccionan unicamente a
los eventos del tipo para el que estan disenados.

# ApplicationEventPublisher

El `ApplicationEventPublisher` se encarga de distribuir eventos.

## Responsabilidades

* Recibe un objeto de evento y notifica a los oyentes relevantes.
* Admite eventos tanto del framework como personalizados.

El `ApplicationEventPublisher` debe ser inyectado en el componente que lo necesite 
a traves del contenedor IoC.

# ApplicationListener

La interfaz `ApplicationListener` permite que los componentes respondan a tipos especificos 
de eventos. Al implementar esta interfaz, se puede definir la logica que se ejecutara cuando
se produzca un evento coincidente.
Funciona de forma sincrona por defecto, procesando eventos en el mismo hilo.

# ApplicationEvent

`ApplicationEvent` sirve como clase base para los eventos en Spring. Proporciona una forma 
estructurada de crear y gestionar eventos personalizados.
Podemos crear nuestro propio evento simplemente creando una clase que extienda de `ApplicationEvent`.
Sirve como carga util que se pasa a los oyentes.

# @EventListener

Es una anotacion a nivel de metodo que registra automaticamente el metodo como oyente 
para un tipo de evento especifico.

## Filtrado de condiciones
`@EventListener` admite logica condicional para gestionar tipos especificos de eventos o
eventos que cumplen ciertos criterios.

# ApplicationEventMulticaster

Los oyentes se registran en `ApplicationEventMulticaster` que actua como distribuidor de todos
los eventos publicados. Durante el inicio de la aplicacion, Spring identifica los componentes
que implementan `ApplicationListener` o que estan anotados con `@EventListener` y los registra en el
distribuidor. Cuando se publica un nuevo evento, el distribuidor recupera todos los oyentes
que coinciden con el tipo de evento y los invoca en orden.

# Orden de ejecucion de oyentes

Los oyentes pueden definir su orden de ejecucion mediante la anotacion `@Order`.

# @Async

La anotacion `@Async` se basa en el ejecutor de tareas de Spring para gestionar las operaciones
asincronas. Por defecto, Spring utiliza un ejecutor simple con un solo subproceso. Para optimizar
el rendimiento o gestionar varios subprocesos de forma eficaz, puede configurar un gruo de subprocesos
personalizado y especificarlo explicitamente para los oyentes de eventos asincronos.

Los oyentes se invocan en el mismo hilo que el publicador, a menos que se especifique una configuracion asincrona.



