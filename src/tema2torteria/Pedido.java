//2026 ITESS-TICS
//Periodo Enero-Junio
//Asignatura Programacion Orientada A Objetos
//Fecha: 20/04/26
//Programador: Emily Navarrete Garcia
//Docente: Francisco Javier Montecillo 

package tema2torteria;


public class Pedido {
    
private Usuario Usuario;
private TORTAS torta;

public Pedido (Usuario usuario, TORTAS Torta) {
    this. Usuario = usuario;
    this. torta = torta;
    }
public String getNombreDeUsuario () {
    return Usuario.getNombre();
   
}
public String getNombreDeTorta () {
    return torta.getNombre();
    
}
public String getPrecio () {
    return precio.getPrecio();
   } 
}


