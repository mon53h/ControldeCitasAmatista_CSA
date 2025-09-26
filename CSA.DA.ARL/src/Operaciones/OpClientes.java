/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Operaciones;

import java.util.ArrayList;
import BD.clsListas;
import Clases.clsCliente;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Usuario
 */
public class OpClientes {
    public boolean Guardar(clsCliente cliente){
        try {
            clsCliente obConsulta = this.Consultar(cliente.getIdentificacion());
            if (obConsulta != null && obConsulta.getIdCliente() == 0) {
                cliente.setIdCliente(clsListas.cntCliente.size()+1);
                return clsListas.cntCliente.add(cliente);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public boolean Actualizar(clsCliente cliente){
        try {
            clsCliente obConsulta = this.Consultar(cliente.getIdentificacion());
            if (obConsulta != null && obConsulta.getIdCliente() > 0) {
                clsListas.cntCliente.remove(obConsulta);
                return clsListas.cntCliente.add(cliente);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public boolean Eliminar(int idCliente){
        try {
            clsCliente obConsulta = this.Consultar(idCliente);
            if (obConsulta != null && obConsulta.getIdCliente() > 0) {
                return clsListas.cntCliente.remove(obConsulta);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public clsCliente Consultar(int idCliente){
        clsCliente obRespuesta = new clsCliente();
        try {
            for (clsCliente cliente : clsListas.cntCliente) {
                if (cliente.getIdCliente() == idCliente) {
                    obRespuesta = cliente;
                    break;
                }
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        return obRespuesta;
    }
    
    public clsCliente Consultar(String identificacion){
        clsCliente obRespuesta = new clsCliente();
        try {
            for (clsCliente cliente : clsListas.cntCliente) {
                if (cliente.getIdentificacion().equals(identificacion)) {
                    obRespuesta = cliente;
                    break;
                }
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        return obRespuesta;
    }
    
    public ArrayList<clsCliente> Listar(){
        return clsListas.cntCliente;
    }
}
