/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Clases.clsServicio;
import Operaciones.OpServicios;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class LServicio {

    private int idServicio;
    private String codigo;
    private clsServicio obServicio;
    private OpServicios opServicio;

    public int getIdCliente() {
        return idServicio;
    }

    public void setIdCliente(int idServicio) {
        this.idServicio = idServicio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public clsServicio getObServicio() {
        return obServicio;
    }

    public void setObServicio(clsServicio obServicio) {
        this.obServicio = obServicio;
    }

    public OpServicios getOpCliente() {
        return opServicio;
    }

    public void setOpServicio(OpServicios opServicios) {
        this.opServicio = opServicios;
    }

    public LServicio() {
        this.opServicio = new OpServicios();
    }

    public LServicio(int idServicio) {
        this.idServicio = idServicio;
        this.opServicio = new OpServicios();
    }

    public LServicio(String codigo) {
        this.codigo = codigo;
        this.opServicio = new OpServicios();
    }

    public LServicio(clsServicio obServicio) {
        this.obServicio = obServicio;
        this.opServicio = new OpServicios();
    }

    public boolean Guardar() {
        return this.opServicio.Guardar(obServicio);
    }

    public boolean Actualizar() {
        return this.opServicio.Actualizar(obServicio);
    }

    public boolean Eliminar() {
        return this.opServicio.Eliminar(idServicio);
    }

    public clsServicio Consultar() {
        if (!this.codigo.isBlank()) {
            return this.opServicio.Consultar(codigo);
        } else {
            return this.opServicio.Consultar(codigo);
        }
    }

    public ArrayList<clsServicio> Listar() {
        return this.opServicio.Listar();
    }
}
