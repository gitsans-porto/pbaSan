package controller;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Query;
import interf.intSiswa;
import java.util.ArrayList;
import java.util.List;
import model.Siswa;

public class cntSiswa implements intSiswa {

    ObjectContainer db;

    public cntSiswa(ObjectContainer db) {
        this.db = db;
    }

    @Override
    public void tambahSiswa(Siswa s) {
        db.store(s);
    }

    @Override
    public void ubahSiswa(String id, Siswa baru) {
        if (cariSiswaByID(id) != null) {
            Query qr = db.query();
            qr.constrain(Siswa.class);
            qr.descend("idSiswa").constrain(id);
            ObjectSet result = qr.execute();

            if (result.hasNext()) {
                Siswa found = (Siswa) result.next();
                found.setNamaSiswa(baru.getNamaSiswa());
                found.setAlamat(baru.getAlamat());
                found.setJurusan(baru.getJurusan());
                found.setJenkel(baru.getJenkel());
                found.setAgama(baru.getAgama());
                db.store(found);
            }
        }
    }

    @Override
    public void hapusSiswa(String id) {
        if (cariSiswaByID(id) != null) {
            Query qr = db.query();
            qr.constrain(Siswa.class);
            qr.descend("idSiswa").constrain(id);
            ObjectSet result = qr.execute();

            if (result.hasNext()) {

                db.delete(result.next());
            }
        }
    }

    @Override
    public Siswa cariSiswaByID(String id) {
        Siswa s = null;
        Query qr = db.query();
        qr.constrain(Siswa.class);
        qr.descend("idSiswa").constrain(id);
        ObjectSet result = qr.execute();

        if (result.hasNext()) {
            s = (Siswa) result.next();
        }
        return s;
    }

    @Override
    public List<Siswa> cariSiswaByJurusan(String jurusan) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public ArrayList<Siswa> cariSiswaByNama(String nama) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Siswa> getAllSiswa() {
    //List<Siswa> listSiswa = null;
    List<Siswa> listSiswa = new ArrayList<>();
        ObjectSet result = db.queryByExample(new Siswa());
        if(result.hasNext()){
            listSiswa = new ArrayList<>();
            while (result.hasNext()){
                Siswa sw = (Siswa) result.next();
                listSiswa.add(sw);
            }
        }
        return listSiswa;
    }

}
