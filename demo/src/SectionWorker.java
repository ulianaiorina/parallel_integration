public class SectionWorker extends Thread {
    private double x_start;
    private double x_end;
    private double y_min;
    private double y_max;
    private int n_x;
    private int n_y;
    private double result;

    public SectionWorker(double x_start, double x_end, double y_min, double y_max, int n_x, int n_y) {
        if (n_x < 1 || n_y < 1) {throw new IllegalArgumentException("n_x and n_y must be >= 1");}
        this.x_start = x_start;
        this.x_end = x_end;
        this.y_min = y_min;
        this.y_max = y_max;
        this.n_x = n_x;
        this.n_y = n_y;
    }

    @Override
    public void run() {
        double dx = (x_end - x_start) / n_x;
        double dy = (y_max - y_min) / n_y;
        double cell_area = dx * dy;

        double h_sum = (Function.h(y_min) + Function.h(y_max)) / 2.0;
        for (int j = 1; j < n_y; j++) {
            h_sum += Function.h(y_min + j * dy);
        }

        double g_sum = (Function.g(x_start) + Function.g(x_end)) / 2.0;
        for (int i = 1; i < n_x; i++) {
            g_sum += Function.g(x_start + i * dx);
        }

        this.result = (n_y * g_sum + n_x * h_sum) * cell_area;
    }

    public double getResult() {
        return result;
    }

}
