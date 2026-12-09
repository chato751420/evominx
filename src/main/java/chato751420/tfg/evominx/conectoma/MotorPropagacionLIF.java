package chato751420.tfg.evominx.conectoma;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MotorPropagacionLIF {

    private final Map<Long, Neurona> mapaNeuronas = new HashMap<>();
    private final Map<Long, List<Sinapsis>> sinapsisSalientes = new HashMap<>();
    private final double factorFuga;

    public MotorPropagacionLIF(ConectomaDatos conectomaDatos, double factorFuga) {
        this.factorFuga = factorFuga;
        for (Neurona neurona : conectomaDatos.getNeuronas()) {
            mapaNeuronas.put(neurona.getId(), neurona);
            sinapsisSalientes.put(neurona.getId(), new ArrayList<>());
        }
        for (Sinapsis sinapsis : conectomaDatos.getSinapsis()) {
            sinapsisSalientes
                    .computeIfAbsent(sinapsis.getIdNeuronaOrigen(), k -> new ArrayList<>())
                    .add(sinapsis);
        }
    }

    public void estimularNeurona(long idNeurona, double corrienteEntrada) {
        Neurona neurona = mapaNeuronas.get(idNeurona);
        if (neurona != null) {
            neurona.setPotencialMembrana(neurona.getPotencialMembrana() + corrienteEntrada);
        }
    }

    public List<Long> ejecutarPasoSimulacion() {
        Map<Long, Double> corrientesAcumuladas = new HashMap<>();

        for (Neurona neurona : mapaNeuronas.values()) {
            if (neurona.isDisparada()) {
                List<Sinapsis> conexiones = sinapsisSalientes.getOrDefault(neurona.getId(), List.of());
                for (Sinapsis sinapsis : conexiones) {
                    corrientesAcumuladas.merge(
                            sinapsis.getIdNeuronaDestino(),
                            sinapsis.getPesoSinaptico(),
                            Double::sum
                    );
                }
            }
        }

        List<Long> neuronasDisparadas = new ArrayList<>();

        for (Neurona neurona : mapaNeuronas.values()) {
            double potencialActual = neurona.getPotencialMembrana();
            double potencialReposo = neurona.getPotencialReposo();
            double potencialConFuga = potencialReposo + (potencialActual - potencialReposo) * factorFuga;
            double corrienteRecibida = corrientesAcumuladas.getOrDefault(neurona.getId(), 0.0);
            double nuevoPotencial = potencialConFuga + corrienteRecibida;

            if (nuevoPotencial >= neurona.getUmbralDisparo()) {
                neurona.setDisparada(true);
                neurona.setPotencialMembrana(potencialReposo);
                neuronasDisparadas.add(neurona.getId());
            } else {
                neurona.setDisparada(false);
                neurona.setPotencialMembrana(nuevoPotencial);
            }
        }

        return neuronasDisparadas;
    }

    public Neurona obtenerNeurona(long idNeurona) {
        return mapaNeuronas.get(idNeurona);
    }
}