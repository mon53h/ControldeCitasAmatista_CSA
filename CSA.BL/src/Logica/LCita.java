/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;

import Clases.clsCita;
import Operaciones.OpCitas;
import java.util.ArrayList;

/**
 *
 * @author Montserrat & Cristopher 
 */
public class LCita {

    private int idCita;
    private clsCita obCita;
    private OpCitas opCitas;

    public int getIdCliente() {
        return idCita;
    }

    public void setIdCliente(int idServicio) {
        this.idCita = idServicio;
    }
/**
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
*/
    public clsCita getObCita() {
        return obCita;
    }

    public void setObCita(clsCita obCita) {
        this.obCita = obCita;
    }

    public OpCitas getOpCliente() {
        return opCitas;
    }

    public void setOpCitas(OpCitas opCitas) {
        this.opCitas = opCitas;
    }

    public LCita() {
        this.opCitas = new OpCitas();
    }

    public LCita(int idCita) {
        this.idCita = idCita;
        this.opCitas = new OpCitas();
    }
/*****************
    public LCita(String codigo) {
        this.codigo = codigo;
        this.opCitas = new OpCitas();
    }
*/
    public LCita(clsCita obCita) {
        this.obCita = obCita;
        this.opCitas = new OpCitas();
    }

    public boolean Guardar() {
        return this.opCitas.Guardar(obCita);
    }

    public boolean Actualizar() {
        return this.opCitas.Actualizar(obCita);
    }

    public boolean Eliminar() {
        return this.opCitas.Eliminar(idCita);
    }

    public clsCita Consultar() {
        if (this.idCita != 0) {
            return this.opCitas.Consultar(idCita);
        } else {
            return this.opCitas.Consultar(idCita);
        }
    }

    public ArrayList<clsCita> Listar() {
        return this.opCitas.Listar();
    }
}
