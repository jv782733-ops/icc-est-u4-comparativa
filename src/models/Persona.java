package models;
public class Persona {
    private String nombre;
    private int edad;
    public int getCriterioOrdenamiento;
    public Persona(String nombre, int edad, int getCriterioOrdenamiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.getCriterioOrdenamiento = getCriterioOrdenamiento;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public int getGetCriterioOrdenamiento() {
        int valorNombre=0;
        for(int i=0;i< nombre.length(); i++)
            valorNombre+= nombre.charAt(i);
        return edad* 100000+ valorNombre;
    }
    
    
    
    
}
