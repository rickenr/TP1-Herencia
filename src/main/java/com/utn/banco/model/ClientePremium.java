package com.utn.banco.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClientePremium extends ClientePersonaFisica {

    private BigDecimal limiteCreditoEspecial;
    private String ejecutivoCuentaAsignado;
    private List<String> beneficiosAdicionales;

    public ClientePremium(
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
            BigDecimal ingresosDeclarados,
            BigDecimal limiteCreditoEspecial,
            String ejecutivoCuentaAsignado,
            List<String> beneficiosAdicionales) {
        super(
                id,
                dni,
                direccion,
                telefono,
                correoElectronico,
                fechaAlta,
                nombre,
                apellido,
                fechaNacimiento,
                profesion,
                ingresosDeclarados);
        this.limiteCreditoEspecial = limiteCreditoEspecial;
        this.ejecutivoCuentaAsignado = ejecutivoCuentaAsignado;
        setBeneficiosAdicionales(beneficiosAdicionales);
    }

    public BigDecimal getLimiteCreditoEspecial() {
        return limiteCreditoEspecial;
    }

    public void setLimiteCreditoEspecial(BigDecimal limiteCreditoEspecial) {
        this.limiteCreditoEspecial = limiteCreditoEspecial;
    }

    public String getEjecutivoCuentaAsignado() {
        return ejecutivoCuentaAsignado;
    }

    public void setEjecutivoCuentaAsignado(String ejecutivoCuentaAsignado) {
        this.ejecutivoCuentaAsignado = ejecutivoCuentaAsignado;
    }

    public List<String> getBeneficiosAdicionales() {
        return new ArrayList<>(beneficiosAdicionales);
    }

    public void setBeneficiosAdicionales(List<String> beneficiosAdicionales) {
        this.beneficiosAdicionales = beneficiosAdicionales == null
                ? new ArrayList<>()
                : new ArrayList<>(beneficiosAdicionales);
    }

    @Override
    public String toString() {
        return "ClientePremium{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", dni='" + getDni() + '\'' +
                ", direccion='" + getDireccion() + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", correoElectronico='" + getCorreoElectronico() + '\'' +
                ", fechaAlta=" + getFechaAlta() +
                ", fechaNacimiento=" + getFechaNacimiento() +
                ", profesion='" + getProfesion() + '\'' +
                ", ingresosDeclarados=" + getIngresosDeclarados() +
                ", limiteCreditoEspecial=" + limiteCreditoEspecial +
                ", ejecutivoCuentaAsignado='" + ejecutivoCuentaAsignado + '\'' +
                ", beneficiosAdicionales=" + beneficiosAdicionales +
                '}';
    }
}
