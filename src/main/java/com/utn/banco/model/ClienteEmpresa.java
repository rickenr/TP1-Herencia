package com.utn.banco.model;

import java.time.LocalDate;

public class ClienteEmpresa extends Cliente {

    private String rubro;
    private String representanteLegal;

    public ClienteEmpresa(
            String id,
            String cuit,
            String direccion,
            String telefono,
            String correoElectronico,
            LocalDate fechaAlta,
            String nombre,
            String razonSocial,
            String rubro,
            String representanteLegal) {
        super(id, nombre, razonSocial, cuit, direccion, telefono, correoElectronico, fechaAlta);
        this.rubro = rubro;
        this.representanteLegal = representanteLegal;
    }

    public String getRazonSocial() {
        return getApellidoORazonSocial();
    }

    public void setRazonSocial(String razonSocial) {
        setApellidoORazonSocial(razonSocial);
    }

    public String getCuit() {
        return getDocumentoOCuit();
    }

    public void setCuit(String cuit) {
        setDocumentoOCuit(cuit);
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    @Override
    public String toString() {
        return "ClienteEmpresa{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", razonSocial='" + getRazonSocial() + '\'' +
                ", cuit='" + getCuit() + '\'' +
                ", direccion='" + getDireccion() + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", correoElectronico='" + getCorreoElectronico() + '\'' +
                ", fechaAlta=" + getFechaAlta() +
                ", rubro='" + rubro + '\'' +
                ", representanteLegal='" + representanteLegal + '\'' +
                '}';
    }
}
