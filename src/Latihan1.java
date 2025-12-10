
import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import model.Siswa;
import java.util.Scanner;
import view.viewSiswa_cmd;

public class Latihan1 {

    public static void main(String[] args) {
        final String DBFileName = "S:/Mata Kuliah/Pemrograman Berorientasi Objek (PBO)/coba.Db4o";
        ObjectContainer db = Db4o.openFile(Db4o.newConfiguration(), DBFileName);
        view.viewSiswa_cmd vSiswa = new viewSiswa_cmd(db);
        Scanner input = new Scanner(System.in);

        short jawab = 0;
        while (jawab != 5) {
            System.out.println("Menu: ");
            System.out.println("1. Input Data");
            System.out.println("2. Tampil Data");
            System.out.println("3. Ubah Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Keluar");
            System.out.println("Pilih Menu [1,2,3,4,5]: ");
            jawab = input.nextShort();
            switch (jawab) {
                case 1 ->
                    vSiswa.input_data();
                case 2 ->
                    vSiswa.tampilkanData();
                case 3 ->
                    vSiswa.ubah_data();
                case 4 ->
                    vSiswa.hapus_data();
                case 5 -> {
                    break;
                }
            }
        }
        db.close(); 
}
}
