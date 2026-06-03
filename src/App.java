import models.Persona;
import models.Resultado;
import utils.Benchmarking;
import controles.SortPersonaMethod;

public class App {
       
    // GENERAR PERSONAS
    
    public static Persona[] generarPersonas(int cantidad) {
        Persona[] personas = new Persona[cantidad];

        for (int i = 0; i < cantidad; i++) {
            String nombre = "Persona " + (i + 1);
            int edad = (int) (Math.random() * 101);
            personas[i] = new Persona(nombre, edad);
        }
        return personas;
    }

    
    // ESCENARIO 1: DESORDENADO
  
    public static void escenarioDesordenado(int n) {
        SortPersonaMethod sort = new SortPersonaMethod();

        Persona[] base = generarPersonas(n);
        Persona[] copiaInsercion = base.clone();
        Persona[] copiaQuick = base.clone();

        long inicio = System.nanoTime();
sort.insertionSort(copiaInsercion);
long fin = System.nanoTime();

Resultado rInsercion = Benchmarking.medirTiempo(
        inicio,
        fin,
        "Insercion",
        "Desordenado",
        n
);

        long inicioQuick = System.nanoTime();
sort.quickSort(copiaQuick);
long finQuick = System.nanoTime();

Resultado rQuick = Benchmarking.medirTiempo(
        inicioQuick,
        finQuick,
        "QuickSort",
        "Desordenado",
        n
);

        imprimir(rInsercion);
        imprimir(rQuick);
    }

    
    // ESCENARIO 2: CASI ORDENADO + 1
    
    public static void escenarioCasiOrdenado(int n) {
        System.out.println("ENTRÉ A CASI ORDENADO");
        SortPersonaMethod sort = new SortPersonaMethod();

        // generar y ordenar base
        Persona[] base = generarPersonas(n);
        
       //sort.quickSort(copiaQuick);

        // nuevo arreglo con una persona más
        Persona[] nuevo = new Persona[n + 1];
        System.arraycopy(base, 0, nuevo, 0, n);
        nuevo[n] = new Persona("Nueva", (int) (Math.random() * 101));

        Persona[] copiaInsercion = nuevo.clone();
        Persona[] copiaQuick = nuevo.clone();

       long inicioInsercion = System.nanoTime();
sort.insertionSort(copiaInsercion);
long finInsercion = System.nanoTime();

Resultado rInsercion = Benchmarking.medirTiempo(
        inicioInsercion,
        finInsercion,
        "Insercion",
        "Casi ordenado + 1 persona",
        n + 1
);

        long inicioQuick = System.nanoTime();
sort.quickSort(copiaQuick);
long finQuick = System.nanoTime();

Resultado rQuick = Benchmarking.medirTiempo(
        inicioQuick,
        finQuick,
        "QuickSort",
        "Casi ordenado + 1 persona",
        n + 1
);
imprimir(rInsercion);
imprimir(rQuick);
    }

   
    // IMPRIMIR RESULTADOS
       public static void imprimir(Resultado r) {
        System.out.println(r.getEscenario());
        System.out.println(r.getAlgoritmo());
        System.out.println(r.getSample());
        System.out.println(r.getTiempoMillis() + " ms");
        System.out.println("-----------------------------");
    }

    
    // MAIN
    
    public static void main(String[] args) {

        
        escenarioDesordenado(1000);
        escenarioCasiOrdenado(1000);

        
        escenarioDesordenado(10000);
        escenarioDesordenado(50000);

        escenarioCasiOrdenado(10000);
        escenarioCasiOrdenado(50000);
    }
}
