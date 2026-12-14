package model;

public class Aturan {
    private int idAturan;
    private String idKerusakan;
    private String idGejala;
    private double bobot;

    public Aturan() {}

    public Aturan(int idAturan, String idKerusakan, String idGejala, double bobot) {
        this.idAturan = idAturan;
        this.idKerusakan = idKerusakan;
        this.idGejala = idGejala;
        this.bobot = bobot;
    }

    public int getIdAturan() { return idAturan; }
    public void setIdAturan(int idAturan) { this.idAturan = idAturan; }

    public String getIdKerusakan() { return idKerusakan; }
    public void setIdKerusakan(String idKerusakan) { this.idKerusakan = idKerusakan; }

    public String getIdGejala() { return idGejala; }
    public void setIdGejala(String idGejala) { this.idGejala = idGejala; }

    public double getBobot() { return bobot; }
    public void setBobot(double bobot) { this.bobot = bobot; }
}
