package pt.ipp.estg.pp.trabalhoso;

public class Consumer implements Runnable {

      private final int id;
      private final TaskQueue queue;
      private final SystemStats stats;

      private Consumer(int id, TaskQueue queue, SystemStats stats){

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




              }
          }catch(InterruptedException e){
              Thread.currentThread().interrupt();
        }

    }
}
