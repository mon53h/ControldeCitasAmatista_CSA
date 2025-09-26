/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Clases.clsCliente;
import Operaciones.OpClientes;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class LCliente {
    private int idCliente;
    private String identificacion;
    private clsCliente obCliente;
    private OpClientes opCliente;

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public clsCliente getObCliente() {
        return obCliente;
    }

    public void setObCliente(clsCliente obCliente) {
        this.obCliente = obCliente;
    }

    public OpClientes getOpCliente() {
        return opCliente;
    }

    public void setOpCliente(OpClientes opCliente) {
        this.opCliente = opCliente;
    }

    public LCliente() {
        this.opCliente = new OpClientes();
    }

    public LCliente(int idCliente) {
        this.idCliente = idCliente;
        this.opCliente = new OpClientes();
    }

    public LCliente(String identificacion) {
        this.identificacion = identificacion;
        this.opCliente = new OpClientes();
    }

    public LCliente(clsCliente obCliente) {
        this.obCliente = obCliente;
        this.opCliente = new OpClientes();
    }
    
    public boolean Guardar(){
        return this.opCliente.Guardar(obCliente);
    }
    
    public boolean Actualizar(){
        return this.opCliente.Actualizar(obCliente);
    }
    
    public boolean Eliminar(){
        return this.opCliente.Eliminar(idCliente);
    }
    
    public clsCliente Consultar(){
        if (!this.identificacion.isBlank()) {
            return this.opCliente.Consultar(identificacion);
        } else {
            return this.opCliente.Consultar(identificacion);
        }
    }
    
    public ArrayList<clsCliente> Listar(){
        return this.opCliente.Listar();
    }
}
