package utils;

import java.util.concurrent.Callable;

import models.Resultado;

public class Benchmarking {
      public static Resultado medirTiempo(
            long inicio,
            long fin,
            String algoritmo,
            String escenario,
            int sample) {

        double duracion = fin - inicio;
        return new Resultado(algoritmo, escenario, sample, duracion, duracion);
    }



}

  