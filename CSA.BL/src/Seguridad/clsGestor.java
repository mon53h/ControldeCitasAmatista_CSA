/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Seguridad;

import Clases.clsCita;
import Clases.clsCliente;
import Clases.clsServicio;
import Interfaces.intzGestor;
import Logica.*;
import java.util.ArrayList;

/**
 *
 * @author Montserrat & Cristopher 
 */
public class clsGestor implements intzGestor {

    private LCliente myCliente;
    private LServicio myServicio;
    private LCita myCita;

    @Override
    public boolean GuardarCliente(clsCliente obCliente) {
        this.myCliente = new LCliente(obCliente);
        return this.myCliente.Guardar();
    }

    @Override
    public boolean ActualizarCliente(clsCliente obCliente) {
        this.myCliente = new LCliente(obCliente);
        return this.myCliente.Actualizar();
    }

    @Override
    public boolean EliminarCliente(int idCliente) {
        this.myCliente = new LCliente(idCliente);
        return this.myCliente.Eliminar();
    }

    @Override
    public clsCliente ConsultarCliente(int idCliente) {
        this.myCliente = new LCliente(idCliente);
        return this.myCliente.Consultar();
    }

    @Override
    public clsCliente ConsultarCliente(String identification) {
        this.myCliente = new LCliente(identification);
        return this.myCliente.Consultar();
    }

    @Override
    public ArrayList<clsCliente> ListarClientes() {
        this.myCliente = new LCliente();
        return this.myCliente.Listar();
    }
//Servicios

    @Override
    public boolean GuardarServicio(clsServicio obServicio) {
        this.myServicio = new LServicio(obServicio);
        return this.myServicio.Guardar();
    }

    @Override
    public boolean ActualizarServicio(clsServicio obServicio) {
        this.myServicio = new LServicio(obServicio);
        return this.myServicio.Actualizar();
    }

    @Override
    public boolean EliminarServicio(int idServicio) {
        this.myServicio = new LServicio(idServicio);
        return this.myServicio.Eliminar();
    }

    @Override
    public clsServicio ConsultarServicio(int idServicio) {
        this.myServicio = new LServicio(idServicio);
        return this.myServicio.Consultar();
    }

    @Override
    public clsServicio ConsultarServicio(String codigo) {
        this.myServicio = new LServicio(codigo);
        return this.myServicio.Consultar();
    }

    @Override
    public ArrayList<clsServicio> ListarServicios() {
        this.myServicio = new LServicio();
        return this.myServicio.Listar();
    }

    @Override
    public boolean AgendarCita(clsCita obCita) {
        this.myCita = new LCita(obCita);
        return this.myCita.Guardar();
    }

    @Override
    public boolean CancelarCita(clsCita obCita) {
        this.myCita = new LCita(obCita);
        return this.myCita.Actualizar();
    }

    @Override
    public boolean EliminarCita(int idCita) {
       this.myCita = new LCita(idCita);
        return this.myCita.Eliminar();
    }

    @Override
    public clsCita ConsultarCita(int idCita) {
       this.myCita = new LCita(idCita);
        return this.myCita.Consultar();
    }

    @Override
    public ArrayList<clsCita> ListarCitas() {
        this.myCita = new LCita();
        return this.myCita.Listar();
    }
}
