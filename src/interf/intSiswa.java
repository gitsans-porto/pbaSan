package interf;

import java.util.ArrayList;
import java.util.List;
import model.Siswa;

public interface intSiswa {
    
    public void tambahSiswa(Siswa s);
    public void ubahSiswa(String id, Siswa baru);
    public void hapusSiswa(String id);
    public Siswa cariSiswaByID(String id);
    public List<Siswa> cariSiswaByJurusan(String jurusan);
    public ArrayList<Siswa> cariSiswaByNama(String nama);
    public List<Siswa> getAllSiswa();
   
}
