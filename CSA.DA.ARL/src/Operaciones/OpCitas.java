package Operaciones;

import java.util.ArrayList;
import BD.clsListas;
import Clases.clsCita;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Usuario
 */
public class OpCitas {
     public boolean Guardar(clsCita cita){
        try {
            clsCita obConsulta = this.Consultar(cita.getIdCita());
            if (obConsulta != null && obConsulta.getIdCita()== 0) {
                cita.setIdCita(clsListas.cntCita.size()+1);
                return clsListas.cntCita.add(cita);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public boolean Actualizar(clsCita cita){
        try {
            clsCita obConsulta = this.Consultar(cita.getIdCita());
            if (obConsulta != null && obConsulta.getIdCita()> 0) {
                clsListas.cntCita.remove(obConsulta);
                return clsListas.cntCita.add(cita);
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
            clsCita obConsulta = this.Consultar(idServicio);
            if (obConsulta != null && obConsulta.getIdCita()> 0) {
                return clsListas.cntCita.remove(obConsulta);
            } else {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public clsCita Consultar(int idServicio){
        clsCita obRespuesta = new clsCita();
        try {
            for (clsCita cita : clsListas.cntCita) {
                if (cita.getIdCita()== idServicio) {
                    obRespuesta = cita;
                    break;
                }
            }
        } catch (Exception ex) {
            Logger.getLogger(OpClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        return obRespuesta;
    }
    
    
    public ArrayList<clsCita> Listar(){
        return clsListas.cntCita;
    }
}
