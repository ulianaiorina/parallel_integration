import java.util.ArrayList;
import java.util.List;

public class Master {
    public static double integrate(int n, int k, double a, double b) {
        int cellsPerSection= Math.max(1, (n + k - 1) / k);
        double sectionWidth = (b - a) / k;

        List<SectionWorker> workers = new ArrayList<>(k);
        List<Thread> threads = new ArrayList<>(k);
        for (int section = 0; section < k; section++) {
            double x_start = a + section * sectionWidth;
            double x_end = (section == k-1) ? b : a + (section+1) * sectionWidth;
            SectionWorker worker = new SectionWorker(x_start, x_end, a, b, cellsPerSection, n);

            workers.add(worker);
            worker.start();
        }
        double result = 0.0;
        try {
            for (int i = 0; i < k; i++) {
                workers.get(i).join();
                result += workers.get(i).getResult();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Computation was interrupted", e);
        }

        return result;
    }
}
