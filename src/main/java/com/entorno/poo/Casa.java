package com.entorno.poo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Casa {
    private String direccion;
    private int numeroHabitaciones;
    private boolean tienePatio;
    private BigDecimal precio;
    private LocalDate fechaConstruccion;
    private List<String> listaResidentes;

    // Constructor por defecto
    public Casa() {
        this.direccion = "Sin dirección";
        this.numeroHabitaciones = 1;
        this.tienePatio = false;
        this.precio = BigDecimal.valueOf(100000);
        this.fechaConstruccion = LocalDate.of(2000, 1, 1);
        this.listaResidentes = new ArrayList<>();
    }

    // Constructor con parámetros
    public Casa(String direccion, int numeroHabitaciones, boolean tienePatio,
                BigDecimal precio, LocalDate fechaConstruccion, List<String> listaResidentes) {
        setDireccion(direccion);
        setNumeroHabitaciones(numeroHabitaciones);
        setTienePatio(tienePatio);
        setPrecio(precio);
        setFechaConstruccion(fechaConstruccion);
        setListaResidentes(listaResidentes);
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        this.direccion = (direccion != null && !direccion.isEmpty()) ? direccion : "Desconocida";
    }

    public int getNumeroHabitaciones() { return numeroHabitaciones; }
    public void setNumeroHabitaciones(int numeroHabitaciones) {
        this.numeroHabitaciones = Math.max(numeroHabitaciones, 1);
    }

    public boolean getTienePatio() { return tienePatio; }
    public void setTienePatio(boolean tienePatio) { this.tienePatio = tienePatio; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) {
        if (precio != null && precio.compareTo(BigDecimal.ZERO) > 0 && precio.compareTo(BigDecimal.valueOf(10000000)) < 0)
            this.precio = precio;
        else
            this.precio = BigDecimal.valueOf(100000);
    }

    public LocalDate getFechaConstruccion() { return fechaConstruccion; }
    public void setFechaConstruccion(LocalDate fechaConstruccion) {
        if (fechaConstruccion != null && !fechaConstruccion.isAfter(LocalDate.now()) && fechaConstruccion.getYear() >= 1900)
            this.fechaConstruccion = fechaConstruccion;
        else
            this.fechaConstruccion = LocalDate.of(2000, 1, 1);
    }

    public List<String> getListaResidentes() { return listaResidentes; }
    public void setListaResidentes(List<String> listaResidentes) {
        this.listaResidentes = (listaResidentes != null) ? listaResidentes : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Casa{" +
                "direccion='" + direccion + '\'' +
                ", numeroHabitaciones=" + numeroHabitaciones +
                ", tienePatio=" + tienePatio +
                ", precio=" + precio +
                ", fechaConstruccion=" + fechaConstruccion +
                ", listaResidentes=" + listaResidentes +
                '}';
    }
}
