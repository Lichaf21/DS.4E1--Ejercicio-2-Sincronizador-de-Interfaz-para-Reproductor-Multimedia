import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface Observador {
    void actualizar(String cancion, String estado);
}

// 2. Interfaz del Sujeto
interface Sujeto {
    void registrarObservador(Observador o);
    void desvincularObservador(Observador o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class ReproductorMultimedia implements Sujeto {
    private List<Observador> observadores;
    private String cancionActual;
    private String estadoActual;

    public ReproductorMultimedia() {
        this.observadores = new ArrayList<>();
        this.cancionActual = "Sin Cancion";
        this.estadoActual = "Detenido";
    }

    @Override
    public void registrarObservador(Observador o) {
        observadores.add(o);
        System.out.println("[REPRODUCTOR] Vista registrada en el sistema.");
    }

    @Override
    public void desvincularObservador(Observador o) {
        observadores.remove(o);
        System.out.println("[REPRODUCTOR] Vista desvinculada del sistema.");
    }

    @Override
    public void notificarObservadores() {
        for (Observador o : observadores) {
            o.actualizar(cancionActual, estadoActual);
        }
    }

    public void cambiarEstado(String nuevaCancion, String nuevoEstado) {
        this.cancionActual = nuevaCancion;
        this.estadoActual = nuevoEstado;
        System.out.println("\n[REPRODUCTOR] Estado cambiado: '" + cancionActual + "' [" + estadoActual + "]");
        notificarObservadores();
    }
}

// 4. Observadores Concretos
class BarraControlInferior implements Observador {
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println("[BARRA INFERIOR] Mostrando: " + cancion + " | Estado: " + estado);
    }
}

class VentanaMiniatura implements Observador {
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println("[VENTANA MINIATURA] Caratula y titulo: " + cancion + " (" + estado + ")");
    }
}

class WidgetPantallaPrincipal implements Observador {
    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println("[WIDGET INICIO] Estado del widget actualizado: " + cancion + " - " + estado);
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   REPRODUCTOR MULTIMEDIA - PATRON OBSERVER       ");
        System.out.println("==================================================\n");

        ReproductorMultimedia reproductor = new ReproductorMultimedia();

        Observador barraInferior = new BarraControlInferior();
        Observador ventanaMiniatura = new VentanaMiniatura();
        Observador widgetInicio = new WidgetPantallaPrincipal();

        System.out.println("--- Registrando vistas de la interfaz ---");
        reproductor.registrarObservador(barraInferior);
        reproductor.registrarObservador(ventanaMiniatura);
        reproductor.registrarObservador(widgetInicio);

        // Cambio de cancion
        reproductor.cambiarEstado("Bohemian Rhapsody - Queen", "Reproduciendo");

        // Pausa
        reproductor.cambiarEstado("Bohemian Rhapsody - Queen", "Pausado");

        // Desvincular ventana miniatura y cambiar de cancion
        System.out.println("\n--- Cerrando Ventana Miniatura ---");
        reproductor.desvincularObservador(ventanaMiniatura);

        reproductor.cambiarEstado("Hotel California - Eagles", "Reproduciendo");
    }
}