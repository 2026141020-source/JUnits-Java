package semana16;

public class prosesador {
    public double p(double m, int t, boolean v) {
        if (m > 0) {
            if (t == 1) {
                if (v) {
                    return m - (m * 0.15) + (m * 0.18);
                } else {
                    return m + (m * 0.18);
                }
            } else if (t == 2) {
                return m + (m * 0.18) + 20;
            }
        }
        return 0;
    }
}
