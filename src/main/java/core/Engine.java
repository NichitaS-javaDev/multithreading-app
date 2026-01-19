package core;

import model.NodeResponse;
import services.WorkerService;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Engine {
    private final ExecutorService pool = Executors.newFixedThreadPool(10);
    private final WorkerService worker = new WorkerService();
    private final EventBus eventBus = new EventBus();

    public void startProcess() {
        List<NodeResponse> ledger = new CopyOnWriteArrayList<>();

        CompletableFuture<Void> branchA = CompletableFuture.runAsync(() -> ledger.add(worker.execute(1)), pool)
                .thenRunAsync(() -> ledger.add(worker.execute(2)), pool)
                .thenRunAsync(() -> ledger.add(worker.execute(5)), pool);

        CompletableFuture<Void> branchB = CompletableFuture.runAsync(() -> ledger.add(worker.execute(6)), pool)
                .thenRunAsync(() -> ledger.add(worker.execute(4)), pool)
                .thenRunAsync(() -> ledger.add(worker.execute(7)), pool);

        CompletableFuture.allOf(branchA, branchB).thenRunAsync(() -> {
            String report = ledger.stream()
                    .map(r -> "Nod" + r.nodeId() + ":OK")
                    .collect(Collectors.joining(" | "));
            eventBus.publish("grand_master_administration", "Raport Agregat: " + report);
        }, pool).join();

        pool.shutdown();
    }
}
