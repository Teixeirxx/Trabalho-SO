package pt.ipp.estg.pp.trabalhoso;

import java.util.concurrent.ThreadLocalRandom;

public class Producer implements Runnable{
    private final int id;
    private final TaskQueue queue;
    private final SystemStats stats;

    public Producer(int id, TaskQueue queue, SystemStats stats){
        this.id = id;
        this.queue = queue;
        this.stats = stats;
    }

    @Override
    public void run() {
        int taskId;
        while ((taskId = stats.criarTarefa()) != -1){
            Task task = new Task(taskId, ThreadLocalRandom.current().nextInt(1, 1000));
            try {
                queue.put(task);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            stats.registarTarefasProduzidas();
        }
    }

    public int getId(){
        return this.id;
    }
}
