package model;

public class Kerusakan {
    private String idKerusakan;
    private String idMotor;
    private String namaKerusakan;
    private String deskripsi;
    private String solusi;
    private String estimasiBiaya;

    public Kerusakan() {}

    public Kerusakan(String idKerusakan, String idMotor, String namaKerusakan, String deskripsi, String solusi, String estimasiBiaya) {
        this.idKerusakan = idKerusakan;
        this.idMotor = idMotor;
        this.namaKerusakan = namaKerusakan;
        this.deskripsi = deskripsi;
        this.solusi = solusi;
        this.estimasiBiaya = estimasiBiaya;
    }

    public String getIdKerusakan() { return idKerusakan; }
    public void setIdKerusakan(String idKerusakan) { this.idKerusakan = idKerusakan; }

    public String getIdMotor() { return idMotor; }
    public void setIdMotor(String idMotor) { this.idMotor = idMotor; }

    public String getNamaKerusakan() { return namaKerusakan; }
    public void setNamaKerusakan(String namaKerusakan) { this.namaKerusakan = namaKerusakan; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getSolusi() { return solusi; }
    public void setSolusi(String solusi) { this.solusi = solusi; }

    public String getEstimasiBiaya() { return estimasiBiaya; }
    public void setEstimasiBiaya(String estimasiBiaya) { this.estimasiBiaya = estimasiBiaya; }
}
