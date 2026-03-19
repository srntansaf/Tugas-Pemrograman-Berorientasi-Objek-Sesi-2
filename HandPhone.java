public class HandPhone {

    String jenis_hp;
    int tahun_pembuatan;

    // Perbaikan 1: penulisan method (public harus di depan, dan gunakan void karena tidak ada return)
    public void setDataHP(String jenis_hp, int tahun_pembuatan) {
        this.jenis_hp = jenis_hp;           // Perbaikan 2: gunakan this agar tidak ambigu
        this.tahun_pembuatan = tahun_pembuatan;
    }

    // Perbaikan 3: method harus mengembalikan nilai
    public String getJenisHP() {
        return jenis_hp;
    }

    // Perbaikan 4: tipe data harus sesuai (tahun = int, bukan String)
    public int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    // Perbaikan 5: penulisan main method yang benar
    public static void main(String[] args) {

        HandPhone hp = new HandPhone(); // Membuat object

        // Perbaikan 6: isi parameter dengan nilai langsung, bukan variabel yang belum ada
        hp.setDataHP("Android", 2022);

        // Perbaikan 7: tambahkan System.out.println dan tanda ;
        System.out.println(hp.getJenisHP());
        System.out.println(hp.getTahunPembuatan());
    }
}