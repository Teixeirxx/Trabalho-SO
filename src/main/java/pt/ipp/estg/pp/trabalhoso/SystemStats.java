package pt.ipp.estg.pp.trabalhoso;

public class SystemStats {

    private final int totalTarefas;
    private int nextId = 1;
    private int tarefasProduzidas = 0;
    private int tarefasProcessadas = 0;
    private final int[] processadasPorConsumidor;
    private final boolean sincronizacaoAtiva;

    public SystemStats(int totalTarefas, int numConsumidores, boolean sincronizacaoAtiva) {
        this.totalTarefas = totalTarefas;
        this.processadasPorConsumidor = new int[numConsumidores];
        this.sincronizacaoAtiva = sincronizacaoAtiva;
    }

    public synchronized int criarTarefa() {
        if (nextId > totalTarefas) {
            return -1;
        }
        return nextId++;
    }

    public synchronized void registarTarefasProduzidas() {
        tarefasProduzidas++;
    }

    private void incrementarContadores(int consumerId) {
        int temp = tarefasProcessadas;
        if (!sincronizacaoAtiva) {
            Thread.yield();
        }
        tarefasProcessadas = temp + 1;
        processadasPorConsumidor[consumerId]++;
    }

    public void registarProcessamento(int consumerId) {
        if (sincronizacaoAtiva) {
            synchronized (this) {
                incrementarContadores(consumerId);
            }
        } else {
            incrementarContadores(consumerId);
        }
    }

    public synchronized int getTarefasProduzidas() {
        return tarefasProduzidas;
    }

    public synchronized int getTarefasProcessadas() {
        return tarefasProcessadas;
    }

    public synchronized int[] getProcessadasPorConsumidor() {
        return processadasPorConsumidor.clone();
    }
}