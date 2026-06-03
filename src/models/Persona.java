package models;
public class Persona {
     private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    // CRITERIO DE ORDENAMIENTO
    public int getCriterioOrdenamiento() {
        return edad;
    }
    }
    
    
    
    

