# Comparacion situacional de algoritmos de ordenamiento.

## Objetivo:
- Comparar el comportamiento de Quicksort e insercion en los arreglos ordeandos y tambien casi ordenados.

### Tabla 1. Escenario: Desordenado

| Tamaño muestra (n) | Tiempo Inserción (ms) | Tiempo QuickSort (ms) | Algoritmo más rápido | Observación |
|--------------------|----------------------|-----------------------|----------------------|-------------|
| 1000               | 6.8956               | 1.1298                | QuickSort            | Arreglo desordenado |
| 10000              | 75.1015              | 2.3857                | QuickSort            | Arreglo desordenado |
| 50000              | 2771.7748            | 34.6028               | QuickSort            | Arreglo desordenado |
### Tabla 2. Arreglo casi oirdenado


| Tamaño muestra (n) | Tiempo Inserción (ms) | Tiempo QuickSort (ms) | Algoritmo más rápido | Observación |
|--------------------|----------------------|-----------------------|----------------------|-------------|
| 1001               | 1.0475               | 0.2408                | QuickSort            | Casi ordenado + 1 persona |
| 10001              | 67.5726              | 2.3208                | QuickSort            | Casi ordenado + 1 persona |
| 50001              | 2748.9839            | 29.2808               | QuickSort            | Casi ordenado + 1 persona |

### ¿Qué algoritmo fue más rápido en el escenario desordenado?
- En el escenario donde el programa estaba  desordenado, el algoritmo QuickSort fue el más rápido ganandole al algoritmo de Inserción en todos los tamaños de muestra que puse.

### ¿Qué algoritmo fue más rápido en el escenario casi ordenado?
- En el escenario casi ordenado, QuickSort también fue el algoritmo más rápido en todos los casos medidos.

### ¿El crecimiento del tamaño de muestra afectó por igual a los dos algoritmos?
- No, el crecimiento del tamaño de la muestra no afectó  por igual a los dos algoritmos.
El algoritmo de Inserción fue afectado porque el tamaño del arreglo aumento, en especial en el  desordenado, donde su tiempo creció.
En QuickSort el crecimiento fue mas controlado, 

### ¿Por qué Inserción puede mejorar cuando el arreglo ya está casi ordenado?
- El algoritmo de Inserción mejora cuando el arreglo está casi ordenado porque:
Realiza menos comparaciones.
La mayoría de los valores ya se encuentran cerca de su posición final.

### ¿Por qué QuickSort suele ser mejor cuando los datos están muy desordenados?
- Es mas eficiente porque:
Tiene una complejidad promedio de O(n log n), mucho mejor que Inserción para grandes volúmenes de datos.

## Conclusiones
- El orden inicial que tienen los datos influye mucho en el tiempo de ejecución, ya que algunos métodos trabajan    mejor cuando la lista ya está casi ordenada.
- QuickSort fue el más rápido en todos los casos, en especial cuando la cantidad de datos es mas grande.
- Elegir bien el algoritmo ayuda ahorra tiempo y recursos, porque un método lento puede volverse no tan  ineficiente al aumentar el tamaño del arreglo.
