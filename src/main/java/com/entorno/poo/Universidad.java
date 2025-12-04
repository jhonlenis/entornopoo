package com.entorno.poo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Universidad {
    private String nombre;
    private String ciudad;
    private int numeroFacultad;
    private boolean publica;
    private BigDecimal presupuesto;
    private LocalDate fechaFundacion;

    public Universidad() {
        this.nombre = "Sin nombre";
        this.ciudad = "Sin ciudad";
        this.numeroFacultad = 1;
        this.publica = true;
        this.presupuesto = BigDecimal.valueOf(50000000);
        this.fechaFundacion = LocalDate.of(1950, 1, 1);
    }

    public Universidad(String nombre, String ciudad, int numeroFacultad, boolean publica,
                       BigDecimal presupuesto, LocalDate fechaFundacion) {
        setNombre(nombre);
        setCiudad(ciudad);
        setNumeroFacultad(numeroFacultad);
        setPublica(publica);
        setPresupuesto(presupuesto);
        setFechaFundacion(fechaFundacion);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        this.nombre = (nombre != null && !nombre.isEmpty()) ? nombre : "Desconocida";
    }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) {
        this.ciudad = (ciudad != null && !ciudad.isEmpty()) ? ciudad : "Desconocida";
    }

    public int getNumeroFacultad() { return numeroFacultad; }
    public void setNumeroFacultad(int numeroFacultad) {
        this.numeroFacultad = Math.max(numeroFacultad, 1);
    }

    public boolean getPublica() { return publica; }
    public void setPublica(boolean publica) { this.publica = publica; }

    public BigDecimal getPresupuesto() { return presupuesto; }
    public void setPresupuesto(BigDecimal presupuesto) {
        if (presupuesto != null && presupuesto.compareTo(BigDecimal.ZERO) > 0)
            this.presupuesto = presupuesto;
        else
            this.presupuesto = BigDecimal.valueOf(50000000);
    }

    public LocalDate getFechaFundacion() { return fechaFundacion; }
    public void setFechaFundacion(LocalDate fechaFundacion) {
        if (fechaFundacion != null && !fechaFundacion.isAfter(LocalDate.now()) && fechaFundacion.getYear() >= 1900)
            this.fechaFundacion = fechaFundacion;
        else
            this.fechaFundacion = LocalDate.of(1950, 1, 1);
    }

    @Override
    public String toString() {
        return "Universidad{" +
                "nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", numeroFacultad=" + numeroFacultad +
                ", publica=" + publica +
                ", presupuesto=" + presupuesto +
                ", fechaFundacion=" + fechaFundacion +
                '}';
    }
}
