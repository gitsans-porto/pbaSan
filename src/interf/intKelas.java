/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interf;

import java.util.List;
import model.Kelas;

/**
 *
 * @author Saif Ali Teyao
 */
public interface intKelas {
    public void tambahKelas(Kelas k);
    public void ubahKelas(String id, Kelas baru);
    public void hapusKelas(String id);
    public Kelas cariKelas(String id);
    public List<Kelas> cariKelasByJurusan(String jurusan);
    public List<Kelas> cariKelasByNama(String nama);
}
