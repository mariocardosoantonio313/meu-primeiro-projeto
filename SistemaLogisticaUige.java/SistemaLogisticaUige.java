import java.util.*;

// Classe que representa uma estrada (aresta do grafo)
class Estrada {
    String destino;
    double distancia;
    double condicao; // 1.0 = Asfalto | >1.0 = Terra batida

    public Estrada(String destino, double distancia, double condicao) {
        this.destino = destino;
        this.distancia = distancia;
        this.condicao = condicao;
    }

    // Calcula o custo real da estrada
    public double getCustoReal() {
        return distancia * condicao;
    }
}

public class SistemaLogisticaUige {

    // Algoritmo de Dijkstra adaptado ao custo real das estradas
    public static void calcularMelhorRota(
            Map<String, List<Estrada>> grafo,
            String partida,
            String destinoFinal) {

        Map<String, Double> custos = new HashMap<>();
        Map<String, String> predecessores = new HashMap<>();

        PriorityQueue<String> fila = new PriorityQueue<>(
                Comparator.comparingDouble(custos::get)
        );

        // Inicialização
        for (String cidade : grafo.keySet()) {
            custos.put(cidade, Double.MAX_VALUE);
            predecessores.put(cidade, null);
        }

        custos.put(partida, 0.0);
        fila.add(partida);

        // Execução do algoritmo
        while (!fila.isEmpty()) {
            String atual = fila.poll();

            if (atual.equals(destinoFinal)) {
                break;
            }

            if (!grafo.containsKey(atual)) {
                continue;
            }

            for (Estrada estrada : grafo.get(atual)) {
                double novoCusto = custos.get(atual) + estrada.getCustoReal();

                if (novoCusto < custos.get(estrada.destino)) {
                    custos.put(estrada.destino, novoCusto);
                    predecessores.put(estrada.destino, atual);
                    fila.add(estrada.destino);
                }
            }
        }

        exibirResultado(partida, destinoFinal, custos, predecessores);
    }

    // Mostra o caminho e o custo final
    private static void exibirResultado(
            String partida,
            String destino,
            Map<String, Double> custos,
            Map<String, String> predecessores) {

        if (custos.get(destino) == Double.MAX_VALUE) {
            System.out.println("Não foi possível encontrar uma rota.");
            return;
        }

        List<String> caminho = new ArrayList<>();
        for (String no = destino; no != null; no = predecessores.get(no)) {
            caminho.add(no);
        }
        Collections.reverse(caminho);

        System.out.println("---- RESULTADO DA OTIMIZAÇÃO (UÍGE) ----");
        System.out.println("Partida: " + partida);
        System.out.println("Destino: " + destino);
        System.out.println("Caminho óptimo: " + caminho);
        System.out.println("Custo total: " + custos.get(destino));
    }

    // Método principal (obrigatório para executar no VS Code)
    public static void main(String[] args) {

        Map<String, List<Estrada>> grafo = new HashMap<>();

        grafo.put("Uíge", Arrays.asList(
                new Estrada("Negage", 60, 1.0),
                new Estrada("Quimbele", 120, 1.5)
        ));

        grafo.put("Negage", Arrays.asList(
                new Estrada("Uíge", 60, 1.0),
                new Estrada("Maquela", 90, 2.0)
        ));

        grafo.put("Quimbele", Arrays.asList(
                new Estrada("Maquela", 80, 1.2)
        ));

        grafo.put("Maquela", new ArrayList<>());

        calcularMelhorRota(grafo, "Uíge", "Maquela");
    }
}
