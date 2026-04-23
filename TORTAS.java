//2026 ITESS-TICS
//Periodo Enero-Junio
//Asignatura Programacion Orientada A Objetos
//Fecha: 20/04/26
//Programador: Emily Navarrete Garcia
//Docente: Francisco Javier Montecillo 

package tema2torteria;

public class TORTAS {
    private final int MAX_INGREDIENTES = 3;
    private String nombre;                          //null
    private String[] ingredientes;                  //null
    private int numeroIngredientes;                 //0
    private float precio;                           //0.0 float

    
    public TORTAS () { 
        ingredientes = new String[MAX_INGREDIENTES];
        numeroIngredientes = 0;
    }
    
    public TORTAS(String nombre, String[] ingredientes, float precio){
        this.nombre = nombre;
        
        //copiar los ingredientes de entrada a mi lista de ingredientes
        this.numeroIngredientes = ingredientes.length; 
        this.ingredientes = new String[this.MAX_INGREDIENTES]; //asignar el espacio de los ingredientes
        for (int i = 0; 1 < numeroIngredientes; i++) //hace el copiado
        this.ingredientes[i]= ingredientes[i]; 
            
     
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public String[] getIngredientes() {
        return ingredientes;
    }

    public float getPrecio() {
        return precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setIngredientes(String[] ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        
        if (ingredientes != null) {
            for (int i = 0; 1 < numeroIngredientes; i++)
                listDeIngredientes += ingredientes
        }
        return "TORTAS{" + "MAX_INGREDIENTES=" + MAX_INGREDIENTES + ", nombre=" + nombre + ", ingredientes=" + ingredientes + ", numeroIngredientes=" + numeroIngredientes + ", precio=" + precio + '}';
    }
    
    //Agr
            
    public void agregarIngredientes(String ingrediente) throws Exception {
        if (numeroIngredientes >= 9) {
        throw new Exception("Maxima cantidad de ingredientes");
    }
        
     ingredientes[numeroIngredientes] = ingrediente;
     numeroIngredientes++;
    }
}             
