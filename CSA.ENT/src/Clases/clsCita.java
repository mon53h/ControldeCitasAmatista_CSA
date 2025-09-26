/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.Date;

/**
 *
 * @author Montserrat & Cristopher 
 */
public class clsCita {

    private int idCita;
    private Date fecha;
    private clsCliente cliente;
    private String comentario;
    private boolean estado;
    private clsServicio servicio;

    public int getIdCita() {
        return idCita;
    }

    public clsServicio getServicio() {
        return servicio;
    }

    public void setServicio(clsServicio servicio) {
        this.servicio = servicio;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public clsCliente getCliente() {
        return cliente;
    }

    public void setCliente(clsCliente cliente) {
        this.cliente = cliente;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public clsCita() {
    }

    public clsCita(int idCita) {
        this.idCita = idCita;
    }

    public clsCita(int idCita, Date fecha, clsCliente cliente, String comentario, boolean estado, clsServicio servicio) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.cliente = cliente;
        this.comentario = comentario;
        this.estado = estado;
        this.servicio = servicio;
    }

    public clsCita(int idCita, Date fecha, clsCliente cliente, String comentario, boolean estado) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.cliente = cliente;
        this.comentario = comentario;
        this.estado = estado;
    }
}
