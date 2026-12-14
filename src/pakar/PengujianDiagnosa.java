package pakar;

import java.util.Arrays;
import java.util.List;
import model.Aturan;
import model.Kerusakan;

public class PengujianDiagnosa {
    public static void main(String[] args) {
        List<Kerusakan> kerusakanList = Arrays.asList(
            new Kerusakan("K01", "M01", "CVT Selip / Roller Aus", "Roller peyang", "Ganti roller", "Rp 150.000"),
            new Kerusakan("K02", "M01", "Fuel Pump Lemah", "Tekanan pompa rendah", "Ganti rotak fuel pump", "Rp 250.000")
        );

        List<Aturan> aturanList = Arrays.asList(
            new Aturan(1, "K01", "G001", 1.0),
            new Aturan(2, "K01", "G002", 1.0),
            new Aturan(3, "K02", "G003", 1.0)
        );

        List<String> gejalaUser = Arrays.asList("G001", "G002");

        MesinInferensi mesin = new MesinInferensi();
        List<HasilEvaluasi> hasil = mesin.prosesDiagnosa(gejalaUser, kerusakanList, aturanList);

        for (HasilEvaluasi h : hasil) {
            System.out.printf("Kerusakan: %s | Kecocokan: %.1f%% | Solusi: %s%n",
                h.getKerusakan().getNamaKerusakan(), h.getPersentaseCocok(), h.getKerusakan().getSolusi());
        }
    }
}
