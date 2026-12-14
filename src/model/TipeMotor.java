package model;

public class TipeMotor {
    private String idMotor;
    private String namaMotor;
    private String jenisMesin;

    public TipeMotor() {}

    public TipeMotor(String idMotor, String namaMotor, String jenisMesin) {
        this.idMotor = idMotor;
        this.namaMotor = namaMotor;
        this.jenisMesin = jenisMesin;
    }

    public String getIdMotor() { return idMotor; }
    public void setIdMotor(String idMotor) { this.idMotor = idMotor; }

    public String getNamaMotor() { return namaMotor; }
    public void setNamaMotor(String namaMotor) { this.namaMotor = namaMotor; }

    public String getJenisMesin() { return jenisMesin; }
    public void setJenisMesin(String jenisMesin) { this.jenisMesin = jenisMesin; }

    @Override
    public String toString() {
        return idMotor + " - " + namaMotor;
    }
}
