package com.utn.banco.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ClientePersonaFisica extends Cliente {

    private LocalDate fechaNacimiento;
    private String profesion;
    private BigDecimal ingresosDeclarados;

    public ClientePersonaFisica(
            String id,
            String dni,
            String direccion,
            String telefono,
            String correoElectronico,
            LocalDate fechaAlta,
            String nombre,
            String apellido,
            LocalDate fechaNacimiento,
            String profesion,
            BigDecimal ingresosDeclarados) {
        super(id, nombre, apellido, dni, direccion, telefono, correoElectronico, fechaAlta);
        this.fechaNacimiento = fechaNacimiento;
        this.profesion = profesion;
        this.ingresosDeclarados = ingresosDeclarados;
    }

    public String getApellido() {
        return getApellidoORazonSocial();
    }

    public void setApellido(String apellido) {
        setApellidoORazonSocial(apellido);
    }

    public String getDni() {
        return getDocumentoOCuit();
    }

    public void setDni(String dni) {
        setDocumentoOCuit(dni);
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public BigDecimal getIngresosDeclarados() {
        return ingresosDeclarados;
    }

    public void setIngresosDeclarados(BigDecimal ingresosDeclarados) {
        this.ingresosDeclarados = ingresosDeclarados;
    }

    public String getNombreCompleto() {
        return getNombre() + " " + getApellido();
    }

    @Override
    public String toString() {
        return "ClientePersonaFisica{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", dni='" + getDni() + '\'' +
                ", direccion='" + getDireccion() + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", correoElectronico='" + getCorreoElectronico() + '\'' +
                ", fechaAlta=" + getFechaAlta() +
                ", fechaNacimiento=" + fechaNacimiento +
                ", profesion='" + profesion + '\'' +
                ", ingresosDeclarados=" + ingresosDeclarados +
                '}';
    }
}
