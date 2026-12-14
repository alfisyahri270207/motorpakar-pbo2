package model;

public class Gejala {
    private String idGejala;
    private String namaGejala;
    private String gambar;

    public Gejala() {}

    public Gejala(String idGejala, String namaGejala, String gambar) {
        this.idGejala = idGejala;
        this.namaGejala = namaGejala;
        this.gambar = gambar;
    }

    public String getIdGejala() { return idGejala; }
    public void setIdGejala(String idGejala) { this.idGejala = idGejala; }

    public String getNamaGejala() { return namaGejala; }
    public void setNamaGejala(String namaGejala) { this.namaGejala = namaGejala; }

    public String getGambar() { return gambar; }
    public void setGambar(String gambar) { this.gambar = gambar; }
}
