package Operaciones;

import java.util.ArrayList;
import BD.clsListas;
import Clases.clsServicio;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Usuario
 */
public class OpServicios {
     public boolean Guardar(clsServicio servicio){
        try {
            clsServicio obConsulta = this.Consultar(servicio.getIdServicio());
            if (obConsulta != null && obConsulta.getIdServicio()== 0) {
                servicio.setIdServicio(clsListas.cntServicio.size()+1);
                return clsListas.cntServicio.add(servicio);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public boolean Actualizar(clsServicio servicio){
        try {
            clsServicio obConsulta = this.Consultar(servicio.getIdServicio());
            if (obConsulta != null && obConsulta.getIdServicio()> 0) {
                clsListas.cntServicio.remove(obConsulta);
                return clsListas.cntServicio.add(servicio);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public boolean Eliminar(int idServicio){
        try {
            clsServicio obConsulta = this.Consultar(idServicio);
            if (obConsulta != null && obConsulta.getIdServicio()> 0) {
                return clsListas.cntServicio.remove(obConsulta);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public clsServicio Consultar(int idServicio){
        clsServicio obRespuesta = new clsServicio();
        try {
            for (clsServicio servicio : clsListas.cntServicio) {
                if (servicio.getIdServicio()== idServicio) {
                    obRespuesta = servicio;
                    break;
                }
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        return obRespuesta;
    }
    
    public clsServicio Consultar(String Codigo){
        clsServicio obRespuesta = new clsServicio();
        try {
            for (clsServicio servicio : clsListas.cntServicio) {
                if (servicio.getCodigo().equals(Codigo)) {
                    obRespuesta = servicio;
                    break;
                }
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        return obRespuesta;
    }
    
    public ArrayList<clsServicio> Listar(){
        return clsListas.cntServicio;
    }
}
