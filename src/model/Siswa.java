package model;


public class Siswa {

    private String idSiswa;
    private String namaSiswa;
    private String Jenkel;
    private String agama;
    private String alamat;
    private String Jurusan;

    public Siswa() {
    }

    public Siswa(String idSiswa, String namaSiswa, String Jenkel, String agama, String alamat, String Jurusan) {
        this.idSiswa = idSiswa;
        this.namaSiswa = namaSiswa;
        this.Jenkel = Jenkel;
        this.agama = agama;
        this.alamat = alamat;
        this.Jurusan = Jurusan;
    }

    public String getIdSiswa() {
        return idSiswa;
    }

 
    public void setIdSiswa(String idSiswa) {
        this.idSiswa = idSiswa;
    }

    public String getNamaSiswa() {
        return namaSiswa;
    }

    public void setNamaSiswa(String namaSiswa) {
        this.namaSiswa = namaSiswa;
    }

    public String getJenkel() {
        return Jenkel;
    }

    public void setJenkel(String Jenkel) {
        this.Jenkel = Jenkel;
    }

    public String getAgama() {
        return agama;
    }

    public void setAgama(String agama) {
        this.agama = agama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getJurusan() {
        return Jurusan;
    }

    public void setJurusan(String Jurusan) {
        this.Jurusan = Jurusan;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Siswa{");
        sb.append("idSiswa=").append(idSiswa);
        sb.append(", namaSiswa=").append(namaSiswa);
        sb.append(", Jenkel=").append(Jenkel);
        sb.append(", agama=").append(agama);
        sb.append(", alamat=").append(alamat);
        sb.append(", Jurusan=").append(Jurusan);
        sb.append('}');
        return sb.toString();
    }
    
}
