package com.practica.abc.dto;

import java.math.BigDecimal;

public class AnalizarEmpleadosDTO {

    private int totalEmpleados;
    private BigDecimal salarioPromedio;
    private int empleadosAltos;

    public AnalizarEmpleadosDTO(int totalEmpleados, BigDecimal salarioPromedio, int empleadosAltos) {
        this.totalEmpleados = totalEmpleados;
        this.salarioPromedio = salarioPromedio;
        this.empleadosAltos = empleadosAltos;
    }

    public int getTotalEmpleados() {
        return totalEmpleados;
    }

    public void setTotalEmpleados(int totalEmpleados) {
        this.totalEmpleados = totalEmpleados;
    }

    public BigDecimal getSalarioPromedio() {
        return salarioPromedio;
    }

    public void setSalarioPromedio(BigDecimal salarioPromedio) {
        this.salarioPromedio = salarioPromedio;
    }

    public int getEmpleadosAltos() {
        return empleadosAltos;
    }

    public void setEmpleadosAltos(int empleadosAltos) {
        this.empleadosAltos = empleadosAltos;
    }
}