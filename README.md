# DS.4E1--Ejercicio-2-Sincronizador-de-Interfaz-para-Reproductor-Multimedia

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio del reproductor multimedia, utilice el patron Observer con el objetivo de desacoplar el motor de reproduccion central de las distintas vistas de la interfaz de usuario (barra inferior, ventana flotante y widget).

El razonamiento de la solucion fue el siguiente:

* La interfaz (Observador): Declara el metodo actualizar que recibe el titulo de la cancion y el estado actual de reproduccion. Esto permite que cualquier vista reaccione pasivamente a los cambios sin hacer consultas periodicas (polling).
* La interfaz (Sujeto): Define las operaciones para registrar, desvincular y notificar observadores.
* El Sujeto Concreto (ReproductorMultimedia): Mantiene la lista interna de observadores, la cancion actual y el estado (reproduciendo, pausado, detenido). Cuando se invoca el metodo cambiarEstado, notifica inmediatamente a todas las vistas registradas.
* Los Observadores Concretos (BarraControlInferior, VentanaMiniatura y WidgetPantallaPrincipal): Implementan la interfaz Observador para actualizar su presentacion visual al recibir la notificacion.

Con esta arquitectura, el reproductor no conoce los detalles visuales de las vistas y se pueden agregar nuevas representaciones en pantalla de forma sencilla.

<img width="947" height="737" alt="image" src="https://github.com/user-attachments/assets/a7b19c94-836f-462b-a4d4-741382fedce6" />
