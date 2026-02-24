package com.mycompany.procesoreportes.logica;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
public class Boleta implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    String numeroBoleta;
    @Basic
    String dniClienteString;
    String specialistaString;
    String tipoMoneda;
    
    @Temporal(TemporalType.DATE)
    Date fecha;


    public Boleta(String numeroBoleta, Date fecha, String dniClienteString, String specialistaString, String tipoMoneda) {
        this.numeroBoleta = numeroBoleta;
        this.fecha = fecha;
        this.dniClienteString = dniClienteString;
        this.specialistaString = specialistaString;
        this.tipoMoneda = tipoMoneda;
    }

    public String getNumeroBoleta() {
        return numeroBoleta;
    }

    public void setNumeroBoleta(String numeroBoleta) {
        this.numeroBoleta = numeroBoleta;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDniClienteString() {
        return dniClienteString;
    }

    public void setDniClienteString(String dniClienteString) {
        this.dniClienteString = dniClienteString;
    }

    public String getSpecialistaString() {
        return specialistaString;
    }

    public void setSpecialistaString(String specialistaString) {
        this.specialistaString = specialistaString;
    }

    public String getTipoMoneda() {
        return tipoMoneda;
    }

    public void setTipoMoneda(String tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }
    
}