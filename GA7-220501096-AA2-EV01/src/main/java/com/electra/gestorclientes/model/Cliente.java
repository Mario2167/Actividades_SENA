package com.electra.gestorclientes.model;

import java.sql.Timestamp;

/** Representa un registro de la tabla cliente. */
public class Cliente {
    private int idCliente;
    private String nit;
    private String razonSocial;
    private String direccion;
    private String estado;
    private Timestamp fechaModificacion;

    public Cliente() { }

    public Cliente(int idCliente, String nit, String razonSocial,
                   String direccion, String estado, Timestamp fechaModificacion) {
        this.idCliente = idCliente;
        this.nit = nit;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.estado = estado;
        this.fechaModificacion = fechaModificacion;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Timestamp getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(Timestamp fechaModificacion) { this.fechaModificacion = fechaModificacion; }
}
