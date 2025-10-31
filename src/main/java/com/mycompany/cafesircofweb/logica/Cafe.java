package com.mycompany.cafesircofweb.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

@Entity
public class Cafe implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String nombreclie;
    private String tipo;
    private String termino;
    private String cantidad;
    private String ubicacionEnvi;

    @Temporal(TemporalType.DATE)
    private Date fechaPedi;

    public Cafe() {
    }

    public Cafe(int id, String tipo, String termino, String cantidad, String ubicacionEnvi) {
        this.id = id;
        this.tipo = tipo;
        this.termino = termino;
        this.cantidad = cantidad;
        this.ubicacionEnvi = ubicacionEnvi;
    }

    public String getNombreclie() {
        return nombreclie;
    }

    public void setNombreclie(String nombreclie) {
        this.nombreclie = nombreclie;
    }

    public Date getFechaPedi() {
        return fechaPedi;
    }

    public void setFechaPedi(Date fechaPedi) {
        this.fechaPedi = fechaPedi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTermino() {
        return termino;
    }

    public void setTermino(String termino) {
        this.termino = termino;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public String getUbicacionEnvi() {
        return ubicacionEnvi;
    }

    public void setUbicacionEnvi(String ubicacionEnvi) {
        this.ubicacionEnvi = ubicacionEnvi;
    }

}
