package pt.ipp.estg.pp.trabalhoso;

public class Main {
    public static void main(String[] args) {
        int producersAmount = Integer.parseInt(args[0]);
        int consumersAmount = Integer.parseInt(args[1]);
        int taks = Integer.parseInt(args[2]);
        int capacity = Integer.parseInt(args[3]);
        Thread[] producers = new Thread[producersAmount];
        Thread[] consumers = new Thread[consumersAmount];
        long time = System.nanoTime();

        TaskQueue queue = new TaskQueue(capacity);
        SystemStats stats = new SystemStats(taks, consumersAmount, true);

        for(int i = 0; i<producersAmount; i++){
            producers[i] = new Thread(new Producer(i, queue, stats));
            producers[i].start();
        }

        for(int i = 0; i<consumersAmount; i++){
            consumers[i] = new Thread(new Consumer(i, queue, stats));
            consumers[i].start();
        }

        for (Thread t : producers){
            try {
                t.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (int i = 0; i<consumersAmount; i++) {
            try {
                queue.put(new Task(-1, -1));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (Thread t : consumers){
            try {
                t.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        long fim = System.nanoTime();
        double tempoMs = (fim - time) / 1_000_000.0;

        System.out.println("Tarefas produzidas: " + stats.getTarefasProduzidas());
        System.out.println("Tarefas processadas: " + stats.getTarefasProcessadas());

        int[] porConsumidor = stats.getProcessadasPorConsumidor();
        for (int i = 0; i < porConsumidor.length; i++) {
            System.out.println("Consumidor " + i + ": " + porConsumidor[i] + " tarefas");
        }

        System.out.printf("Tempo total: %.3f ms%n", tempoMs);
    }
}
