package pakar;

import java.util.*;
import model.Aturan;
import model.Kerusakan;

public class MesinInferensi {

    public List<HasilEvaluasi> prosesDiagnosa(List<String> gejalaDipilih, List<Kerusakan> daftarKerusakan, List<Aturan> daftarAturan) {
        List<HasilEvaluasi> hasilList = new ArrayList<>();

        for (Kerusakan k : daftarKerusakan) {
            double totalBobotAturan = 0.0;
            double bobotCocok = 0.0;

            for (Aturan a : daftarAturan) {
                if (a.getIdKerusakan().equals(k.getIdKerusakan())) {
                    totalBobotAturan += a.getBobot();
                    if (gejalaDipilih.contains(a.getIdGejala())) {
                        bobotCocok += a.getBobot();
                    }
                }
            }

            if (totalBobotAturan > 0 && bobotCocok > 0) {
                double persentase = (bobotCocok / totalBobotAturan) * 100.0;
                hasilList.add(new HasilEvaluasi(k, persentase));
            }
        }

        Collections.sort(hasilList);
        return hasilList;
    }
}
