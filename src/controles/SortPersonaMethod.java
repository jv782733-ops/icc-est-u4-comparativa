package controles;

import models.Persona;

public class SortPersonaMethod {
     public void insertionSort(Persona[] personas) {
        for (int i = 1; i < personas.length; i++) {
            Persona key = personas[i];
            int j = i - 1;

            while (j >= 0 &&
                   personas[j].getCriterioOrdenamiento() > key.getCriterioOrdenamiento()) {
                personas[j + 1] = personas[j];
                j--;
            }
            personas[j + 1] = key;
        }
   }



  // MÉTODO PÚBLICO (EL QUE LLAMA EL APP)
    public void quickSort(Persona[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    // MÉTODO PRIVADO (RECURSIVO)
    private void quickSort(Persona[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(Persona[] arr, int low, int high) {
        Persona pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getEdad() <= pivot.getEdad()) {
                i++;
                Persona temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Persona temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

   
}