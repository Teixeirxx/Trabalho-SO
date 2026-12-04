package pt.ipp.estg.pp.trabalhoso;

public class Consumer implements Runnable {

      private final int id;
      private final TaskQueue queue;
      private final SystemStats stats;

      public Consumer(int id, TaskQueue queue, SystemStats stats){

          this.id = id;
          this.queue = queue;
          this.stats = stats;
      }

    @Override
    public void run() {

          try{
              while(true){
                  Task task = queue.take();

                  if(task.isPoisonPill()){
                      break;
                  }

                  long resultado = (long) task.getValor() * task.getValor();
                  Thread.sleep(5);

                  stats.registarProcessamento(id);

                  System.out.println("O consumidor " + (this.id) + " processou a tarefa " + task.getId() + ": " + task.getValor() + "^2 = " + resultado);
              }
          }catch(InterruptedException e){
              Thread.currentThread().interrupt();
        }

    }

    public int getId() {
          return this.id;
      }
}
