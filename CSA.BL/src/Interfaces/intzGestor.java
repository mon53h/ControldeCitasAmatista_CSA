
package Interfaces;

import Clases.clsCita;
import Clases.clsCliente;
import Clases.clsServicio;
import java.util.ArrayList;

/**
 *
 * @author Montserrat & Cristopher 
 */
public interface intzGestor {
    //Clientes
    public boolean GuardarCliente(clsCliente obCliente);
    public boolean ActualizarCliente(clsCliente obCliente);
    public boolean EliminarCliente(int idCliente);
    public clsCliente ConsultarCliente(int idCliente);
    public clsCliente ConsultarCliente(String identification);
    public ArrayList<clsCliente> ListarClientes();
    //Servicios
    public boolean GuardarServicio(clsServicio obServicio);
    public boolean ActualizarServicio(clsServicio obServicio);
    public boolean EliminarServicio(int idServicio);
    public clsServicio ConsultarServicio(int idServicio);
    public clsServicio ConsultarServicio(String codigo);
    public ArrayList<clsServicio> ListarServicios();
    
    //Citas
    public boolean AgendarCita(clsCita obCita);
    public boolean CancelarCita(clsCita obCita);
    public boolean EliminarCita(int idCita);
    public clsCita ConsultarCita(int idCita);
    public ArrayList<clsCita> ListarCitas();
}
