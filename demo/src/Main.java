import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static double result_exact = 99.96455487304227;
    private static int[] n_values = {10, 100, 1000, 10000, 100000};
    private static int[] k_values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    public static void main(String[] args) throws IOException {
        System.out.println("Warming up JVM...");
        for (int i = 0; i < 20; i++) {
            Master.integrate(1000, 4, -Math.PI, Math.PI);
            Master.integrate(100, 2, -Math.PI, Math.PI);
        }

        List<Result> results = new ArrayList<>();
        String diff_header = String.format("Diff to %.14f", result_exact);
        System.out.printf("%8s %3s %20s %30s %18s\n", "n", "k", "Integral", diff_header, "Time (ms)");

        for (int n : n_values) {
            for (int k : k_values) {
                long t_start = System.nanoTime();
                double value = Master.integrate(n, k, -Math.PI, Math.PI);
                long t_end = System.nanoTime();
                Result result = new Result(n, k, value, Math.abs(value - result_exact), (t_end - t_start) / 1000000.0);
                results.add(result);
                System.out.printf("%8d %3d %20.14f %30.14f %18.3f\n", result.n(), result.k(), result.integral(), result.diff(), result.time_ms());
            }
        }

        Path csv = Path.of("results2.csv");
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(csv))) {
            writer.println("n,k,integral,difference,time_ms");
            for (Result r : results) {
                writer.printf("%d,%d,%.14f,%.14f,%.3f\n", r.n(), r.k(), r.integral(), r.diff(), r.time_ms());
            }
        }
        System.out.println("CSV saved: " + csv.toAbsolutePath());
    }
}
