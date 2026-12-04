package pt.ipp.estg.pp.trabalhoso;

public class Task {

    private final int id;
    private final int valor;

    public Task(int id, int valor){
        this.id = id;
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public int getValor(){
        return valor;
    }

    public boolean isPoisonPill(){
        return this.id == -1;
    }
}
