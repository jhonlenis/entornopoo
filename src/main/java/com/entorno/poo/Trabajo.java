package com.entorno.poo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Trabajo {
    private String empresa;
    private String puesto;
    private BigDecimal salario;
    private int horasSemana;
    private boolean remoto;
    private LocalDate fechaInicio;

    public Trabajo() {
        this.empresa = "Sin empresa";
        this.puesto = "Sin puesto";
        this.salario = BigDecimal.valueOf(1000000);
        this.horasSemana = 40;
        this.remoto = false;
        this.fechaInicio = LocalDate.of(2020, 1, 1);
    }

    public Trabajo(String empresa, String puesto, BigDecimal salario, int horasSemana,
                   boolean remoto, LocalDate fechaInicio) {
        setEmpresa(empresa);
        setPuesto(puesto);
        setSalario(salario);
        setHorasSemana(horasSemana);
        setRemoto(remoto);
        setFechaInicio(fechaInicio);
    }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) {
        this.empresa = (empresa != null && !empresa.isEmpty()) ? empresa : "Desconocida";
    }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) {
        this.puesto = (puesto != null && !puesto.isEmpty()) ? puesto : "Sin puesto";
    }

    public BigDecimal getSalario() { return salario; }
    public void setSalario(BigDecimal salario) {
        if (salario != null && salario.compareTo(BigDecimal.ZERO) > 0 && salario.compareTo(BigDecimal.valueOf(10000000)) < 0)
            this.salario = salario;
        else
            this.salario = BigDecimal.valueOf(1000000);
    }

    public int getHorasSemana() { return horasSemana; }
    public void setHorasSemana(int horasSemana) {
        this.horasSemana = (horasSemana >= 0 && horasSemana <= 80) ? horasSemana : 40;
    }

    public boolean getRemoto() { return remoto; }
    public void setRemoto(boolean remoto) { this.remoto = remoto; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) {
        if (fechaInicio != null && !fechaInicio.isAfter(LocalDate.now()) && fechaInicio.getYear() >= 1900)
            this.fechaInicio = fechaInicio;
        else
            this.fechaInicio = LocalDate.of(2020, 1, 1);
    }

    @Override
    public String toString() {
        return "Trabajo{" +
                "empresa='" + empresa + '\'' +
                ", puesto='" + puesto + '\'' +
                ", salario=" + salario +
                ", horasSemana=" + horasSemana +
                ", remoto=" + remoto +
                ", fechaInicio=" + fechaInicio +
                '}';
    }
}
