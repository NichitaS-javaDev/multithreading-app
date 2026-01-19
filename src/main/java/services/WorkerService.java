package services;

import model.NodeResponse;

public class WorkerService {
    public NodeResponse execute(int id) {
        try {
            System.out.println("[WORKER] Nodul " + id + " pornește procesarea...");
            Thread.sleep((long) (Math.random() * 1000 + 500));
            return new NodeResponse(id, "Result_From_" + id, true, System.currentTimeMillis());
        } catch (InterruptedException e) {
            return new NodeResponse(id, null, false, 0);
        }
    }
}
