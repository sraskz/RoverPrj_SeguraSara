
/**
 * Write a description of class Rover here.
 * 
 * @author Sara Segura 
 * @version 1
 */

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class Rover
{
    
    private String nombrePila;
    private String codigo;
    private int posicionInicialX;
    private int posicionInicialY;
    private int posicionActualX;
    private int posicionActualY;
    private double potenciaInicial;
    private double potenciaDisponible;
    private int recargasRealizadas;
    private int cantidadDetecciones;
    private double costoMovimiento;
    private double costoDeteccion;
    private List<List<String>> mandatosExitosos;
    private List<List<String>> mandatosFallidos;
    private int recargasMaximas;
    private int cantidadRecargas; 
    

    
    public Rover(String nombrePilaP)
    {
      this(nombrePilaP, 25.0);  
        
    }
    public Rover(String nombrePilaP, double potencia)
    {
    this.nombrePila = nombrePilaP;
    potenciaInicial = potencia;
    potenciaDisponible = potencia;
    posicionInicialX = 0;
    posicionInicialY = 0;
    posicionActualX = posicionInicialX;
    posicionActualY = posicionInicialY;
    recargasRealizadas = 0;
    cantidadDetecciones = 0;
    mandatosExitosos = new ArrayList<>();
    mandatosFallidos = new ArrayList<>();
    costoMovimiento = 0.50;
    costoDeteccion = 0.25;
    recargasMaximas = 5;
    codigo = "RVR-" + System.currentTimeMillis() % 100000;   
    }
    public void moverIzquierda() {
        if (validarPotenciaActual()) {
        if (!detectarFuga()) {
            posicionActualX -= 1;
            potenciaDisponible -= costoMovimiento;
            registrarMandato("Desplazamiento Izquierda", "Posible");
        } else {
            registrarMandato("Desplazamiento Izquierda", "No posible: fuga detectada");
        }
        } else {
            registrarMandato("Desplazamiento Izquierda", "No posible: potencia insuficiente");
        }
    }
    public void moverDerecha() {
        if (validarPotenciaActual()) {
            if (!detectarFuga()) {
                posicionActualX += 1;
                potenciaDisponible -= costoMovimiento;
                registrarMandato("Desplazamiento Derecha", "Posible");
            } else {
                registrarMandato("Desplazamiento Derecha", "No posible: fuga detectada");
            }
        } else {
            registrarMandato("Desplazamiento Derecha", "No posible: potencia insuficiente");
        }
    }
    public void moverArriba() {
        if (validarPotenciaActual()) {
            if (!detectarFuga()) {
                posicionActualY += 1;
                potenciaDisponible -= costoMovimiento;
                registrarMandato("Desplazamiento Arriba", "Posible");
            } else {
                registrarMandato("Desplazamiento Arriba", "No posible: fuga detectada");
            }
        } else {
            registrarMandato("Desplazamiento Arriba", "No posible: potencia insuficiente");
        }
    }
    public void moverAbajo() {
        if (validarPotenciaActual()) {
            if (!detectarFuga()) {
                posicionActualY -= 1;
                potenciaDisponible -= costoMovimiento;
                registrarMandato("Desplazamiento Abajo", "Posible");
            } else {
                registrarMandato("Desplazamiento Abajo", "No posible: fuga detectada");
            }
        } else {
            registrarMandato("Desplazamiento Abajo", "No posible: potencia insuficiente");
        }
    }
    private boolean detectarFuga() {
        cantidadDetecciones++;
        potenciaDisponible -= costoDeteccion;
        Random random = new Random();
        return random.nextDouble() >= 0.5;
    }
    public String consultarPosicionActual() {
        return "Posición actual (x,y): " + posicionActualX + ", " + posicionActualY;
    }
    public double getPotenciaDisponible() {
        return potenciaDisponible;
    }
    public void recargarUnidadesPotencia(double potencia) {
        if (validarRecarga()) {
            potenciaDisponible += potencia;
            cantidadRecargas++;
            registrarMandato("Recarga (" + potencia + ")", "Posible");
        } else {
            registrarMandato("Recarga (" + potencia + ")", "No posible: recargas agotadas");
        }
    }
    private boolean validarRecarga() {
        return (cantidadRecargas < recargasMaximas) ? true : false;
    }
    private boolean validarPotenciaActual() {
        double costoMinimo = costoMovimiento + costoDeteccion;
        return potenciaDisponible >= costoMinimo;
    }
    private String determinarFechaHoraActual() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }
    private void registrarMandato(String tipoMandato, String estatusMandato) {
        ArrayList<String> mandato = new ArrayList<>();
        mandato.add(tipoMandato);
        mandato.add(estatusMandato);
        mandato.add(determinarFechaHoraActual());
        if ("Posible".compareTo(estatusMandato) == 0) {
        mandatosExitosos.add(mandato);
        } else {
        mandatosFallidos.add(mandato);
        }
    }
    public String toString() {
        String msg = "";
        msg += "========== Ficha del Rover ==========\n";
        msg += "Código: " + codigo + "\n";
        msg += "Nombre: " + nombrePila + "\n";
        msg += "Potencia (inicial/disponible): " + String.format("%.2f / %.2f", potenciaInicial, potenciaDisponible) + "\n";
        msg += "Posición (inicial → actual): (" + posicionInicialX + "," + posicionInicialY + ") → (" + posicionActualX + "," + posicionActualY + ")\n";
        msg += "Costos (mov/detección): " + String.format("%.2f / %.2f", costoMovimiento, costoDeteccion) + "\n";
        msg += "Recargas (realizadas/máximas): " + cantidadRecargas + "/" + recargasMaximas + "\n";
        msg += "Detecciones de fuga realizadas: " + cantidadDetecciones + "\n";
        msg += "=====================================\n\n";
        msg += "---- Registro de Mandatos EXITOSOS ----\n";
        msg += String.format(" %-4s %-17s %-30s %-20s%n", "N°", "Fecha", "Mandato",
        "Estado");
        for (int i = 0; i < mandatosExitosos.size(); i++) {
        List<String> m = mandatosExitosos.get(i);
        String tipo = (m.size() > 0) ? m.get(0) : "";
        String estado = (m.size() > 1) ? m.get(1) : "";
        String fecha = (m.size() > 2) ? m.get(2) : "";
        msg += String.format(" %-4d %-17s %-30s %-20s%n", (i + 1), fecha, tipo, estado);
        }
        if (mandatosExitosos.isEmpty()) {
        msg += " (sin registros)\n";
        }
        msg += "\n";
        msg += "---- Registro de Mandatos FALLIDOS ----\n";
        msg += String.format(" %-4s %-17s %-30s %-20s%n", "N°", "Fecha", "Mandato",
        "Estado");
        for (int i = 0; i < mandatosFallidos.size(); i++) {
        List<String> m = mandatosFallidos.get(i);
        String tipo = (m.size() > 0) ? m.get(0) : "";
        String estado = (m.size() > 1) ? m.get(1) : "";
        String fecha = (m.size() > 2) ? m.get(2) : "";
        msg += String.format(" %-4d %-17s %-30s %-20s%n", (i + 1), fecha, tipo, estado);
        }
        if (mandatosFallidos.isEmpty()) {
        msg += " (sin registros)\n";
        }
        return msg;
    }
}
