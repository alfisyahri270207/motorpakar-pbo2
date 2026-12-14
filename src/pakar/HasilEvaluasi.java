package pakar;

import model.Kerusakan;

public class HasilEvaluasi implements Comparable<HasilEvaluasi> {
    private Kerusakan kerusakan;
    private double persentaseCocok;

    public HasilEvaluasi(Kerusakan kerusakan, double persentaseCocok) {
        this.kerusakan = kerusakan;
        this.persentaseCocok = persentaseCocok;
    }

    public Kerusakan getKerusakan() { return kerusakan; }
    public double getPersentaseCocok() { return persentaseCocok; }

    @Override
    public int compareTo(HasilEvaluasi o) {
        return Double.compare(o.persentaseCocok, this.persentaseCocok);
    }
}
