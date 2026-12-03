/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba3hilos;

/**
 *
 * @author Abril
 */

public class ControladorDescargas {

    private VentanaVisual vista;
    private Descarga[] descargas;
    private Thread[] hilos;

    private int completadas;
    private int finalizadas;
    private boolean ejecutando;

    public ControladorDescargas(VentanaVisual vista) {
        this.vista = vista;
        descargas = new Descarga[3];
        hilos = new Thread[3];
    }

    public synchronized void iniciarDescargas() {
        if (ejecutando) {
            return;
        }

        completadas = 0;
        finalizadas = 0;
        ejecutando = true;

        vista.reiniciar();
        vista.presionadoUno(true);
        vista.agregarMensaje("Iniciando descargas...");

        for (int i = 0; i < 3; i++) {
            descargas[i] = new Descarga(i + 1, vista, this);
            hilos[i] = new Thread(descargas[i]);
        }

        for (int i = 0; i < 3; i++) {
            hilos[i].start();
        }
    }

    public synchronized void cancelarDescargas() {
        if (!ejecutando) {
            return;
        }

        vista.agregarMensaje("Cancelando descargas..");
        for (int i = 0; i < 3; i++) {
            descargas[i].cancelar();
            hilos[i].interrupt();
        }
    }

    public synchronized void notificarFinalizacion(boolean completada) {
        finalizadas++;
        
        if (completada) {
            completadas++;
        }
        
        if (finalizadas == 3) {
            if (completadas == 3) {
                vista.agregarMensaje("Todas las descargas han finalizado.");
            }else {
                vista.agregarMensaje("Proceso de descargas detenido.");
            }

            ejecutando = false;
            vista.presionadoUno(false);
        }
    }
}
