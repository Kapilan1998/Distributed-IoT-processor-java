public class Simulator {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        WebClient client = WebClient.create("http://localhost:8081");

        // Simulate 100,000 devices sending data
        for (int i = 0; i < 100000; i++) {
            int deviceId = i;
            executor.submit(() -> {
                SensorEvent event = new SensorEvent("DEV-" + deviceId, Math.random() * 50, 60, System.currentTimeMillis(), "OK");
                client.post()
                        .uri("/v1/telemetry")
                        .bodyValue(event)
                        .retrieve()
                        .toBodilessEntity()
                        .subscribe();
            });
        }
    }
}