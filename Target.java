public class Target {
    private int id;
    private String namaTarget;
    private int hargaBounty;

    // Constructor buat insert data baru
    public Target(String namaTarget, int hargaBounty) {
        this.namaTarget = namaTarget;
        this.hargaBounty = hargaBounty;
    }

    // Constructor lengkap dengan id dari database
    public Target(int id, String namaTarget, int hargaBounty) {
        this.id = id;
        this.namaTarget = namaTarget;
        this.hargaBounty = hargaBounty;
    }

    // Enkapsulasi Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaTarget() { return namaTarget; }
    public void setNamaTarget(String namaTarget) { this.namaTarget = namaTarget; }

    public int getHargaBounty() { return hargaBounty; }
    public void setHargaBounty(int hargaBounty) { this.hargaBounty = hargaBounty; }
}