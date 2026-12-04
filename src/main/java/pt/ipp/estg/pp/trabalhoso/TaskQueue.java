package pt.ipp.estg.pp.trabalhoso;

import java.util.concurrent.Semaphore;

public class TaskQueue {
    private final Task[] taskBuffer;
    private int head;
    private int tail;
    private final Semaphore espacosLivres;
    private final Semaphore itensDisponiveis;
    private final Semaphore mutex;

    public TaskQueue(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade tem de ser maior que 0");
        }
        this.taskBuffer = new Task[capacidade];
        this.head = 0;
        this.tail = 0;
        this.espacosLivres = new Semaphore(capacidade);
        this.itensDisponiveis = new Semaphore(0);
        this.mutex = new Semaphore(1);
    }

    public void put(Task task) throws InterruptedException{
        espacosLivres.acquire();
        mutex.acquire();
        try {
            taskBuffer[tail] = task;
            tail = (tail + 1) % taskBuffer.length;
            itensDisponiveis.release();
        }finally {
            mutex.release();
        }
    }

    public Task take() throws InterruptedException{
        itensDisponiveis.acquire();
        mutex.acquire();
        Task tempTask;
        try {
            tempTask = taskBuffer[head];
            taskBuffer[head] = null;
            head = (head + 1) % taskBuffer.length;
            espacosLivres.release();
        }finally {
            mutex.release();
        }
        return tempTask;
    }
}