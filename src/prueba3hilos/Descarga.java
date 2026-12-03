/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba3hilos;
import java.util.Random;

/**
 *
 * @author Abril
 */
public class Descarga implements Runnable {
    private int numero;
    private VentanaVisual vista;
    private ControladorDescargas controlador;
    private volatile boolean cancelado = false; //da mas visibilidad porque podria cambiar
    
    public Descarga(int numero, VentanaVisual vista, ControladorDescargas controlador) {
        this.numero = numero;
        this.vista = vista;
        this.controlador = controlador;
    }

    public void cancelar() {
        cancelado = true;
    }

    @Override
    public void run() {
        Random rand = new Random();
        int carga = 100 + (numero - 1) * 150 + rand.nextInt(150);   
        boolean completada = false;
        
        try {
            for (int progreso =10 ;progreso<=100;progreso+=10) {

                if (cancelado) {
                    break;
                }
                Thread.sleep(carga);
                if (cancelado) {
                    break;
                }
                
                vista.actualizarBarra(numero, progreso);
                vista.agregarMensaje("Archivo " + numero
                        + ": descarga al " + progreso + "%");

                if (progreso == 100) {
                    completada = true;
                }
            }

        } catch (InterruptedException e) {
            cancelado = true;
            Thread.currentThread().interrupt();

        }

         if (completada) {
               vista.agregarMensaje("Archivo " + numero+ ": descarga completada");
         } else {
                 vista.agregarMensaje("Archivo " + numero + ": descarga cancelada");
        }

          controlador.notificarFinalizacion(completada);
        
    }
}