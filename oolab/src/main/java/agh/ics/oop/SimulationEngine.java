package agh.ics.oop;

import agh.ics.oop.model.Vector2d;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimulationEngine{
    private final List<Simulation> simulations;
    private final List<Thread> threads = new ArrayList<>();
    private final ExecutorService executorService = Executors.newFixedThreadPool(4);

    public SimulationEngine(){
        this.simulations = new ArrayList<>();
    }

    SimulationEngine(List<Simulation> simulations) {
        this.simulations = simulations;
    }

    public void runSync() {
        for(Simulation simulation : simulations) {
            simulation.run();
        }
    }

    public void runAsync() {
        for(Simulation simulation : simulations) {
            Thread thread = new Thread(simulation);
            threads.add(thread);
            thread.start();
        }

        //awaitSimulationEnd();
    }

    public void runAsyncInThreadPool() {
        for(Simulation simulation : simulations) {
            executorService.submit(simulation);
        }
        //awaitSimulationEnd();
    }

    public void submitToThreadPool(Simulation simulation) {
        simulations.add(simulation);
        executorService.submit(simulation);
    }


    public void awaitSimulationEnd() {
        try {
            for (Thread thread : threads) {
                thread.join();
            }
            executorService.shutdown();
            executorService.awaitTermination(10, TimeUnit.SECONDS);
        }catch(InterruptedException e){
            System.err.println("Thread was interrupted: " +  e.getMessage());
        }
    }
}
