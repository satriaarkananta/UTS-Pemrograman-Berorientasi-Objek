//superclass Pegawai yang memiliki atribut nama, id pegawai, dan posisi.
//abstract class karena ada subclass yang akan mengimplementasikan metode hitungGaji() yang berbeda-beda.
abstract class Pegawai{
    private String Nama;   //Atribut nama untuk menyimpan Nama pegawai
    private String IdPegawai;   //Atribut idPegawai untuk menyimpan ID pegawai
    private String Posisi;   //Atribut Posisi untuk menyimpan Posisi pegawai

    // Constructor untuk menginisialisasi nilai awal atribut saat objek dibuat dengan "new"
    public Pegawai(String Nama, String IdPegawai, String Posisi) {
        this.Nama = Nama;   //Menginisialisasi atribut Nama dengan nilai yang diberikan saat objek dibuat.
        this.IdPegawai = IdPegawai;   //Menginisialisasi atribut IdPegawai dengan nilai yang diberikan saat objek dibuat.
        this.Posisi = Posisi;   //Menginisialisasi atribut Posisi dengan nilai yang diberikan saat objek dibuat.
    }

    // Get method untuk membaca/mendapatkan nilai nama, id pegawai, dan posisi
    public String getNama() {   //get method untuk mendapatkan nilai nama
        return Nama;   //return untuk mengembalikan nilai nama
    }

    public String getIdPegawai() {  
        return IdPegawai;   
    }

    public String getPosisi() {  
        return Posisi;   
    }

    // Set method untuk mengubah/mengatur nilai nama, id pegawai, dan posisi
    public void setNama(String Nama) {   //set method untuk mengubah nilai nama
        this.Nama = Nama;   //Mengubah nilai atribut Nama dengan nilai yang diberikan saat objek dibuat.
    }
    
    public void setIdPegawai(String IdPegawai) {  
        this.IdPegawai = IdPegawai;  
    }

    public void setPosisi(String Posisi) {  
        this.Posisi = Posisi;   
    }

    public abstract double hitungGaji();   //metode abstrak untuk menghitung gaji pegawai.

    // Metode untuk menampilkan informasi pegawai
    public void TampilkanInfo() {   //metode untuk menampilkan informasi pegawai
        System.out.println("====================================");   //Menampilkan garis pemisah ke layar
        System.out.println("Informasi Pegawai:");   //Menampilkan judul informasi pegawai ke layar
        System.out.println("Nama: " + Nama);   //Menampilkan nama pegawai ke layar
        System.out.println("ID Pegawai: " + IdPegawai);   //Menampilkan ID pegawai ke layar
        System.out.println("Posisi: " + Posisi);   //Menampilkan posisi pegawai ke layar
        System.out.printf(java.util.Locale.forLanguageTag("id-ID"), "Total Gaji: Rp%,.2f", hitungGaji());   //Menampilkan gaji pegawai ke layar dengan memanggil metode hitungGaji()
        System.out.println();   //Menampilkan baris kosong ke layar
    }
}   //Penutup class Pegawai

    //subclass menggunakan keyword "extends" dan "super"
    class PegawaiTetap extends Pegawai {
        private double GajiBulanan;   //Atribut tambahan untuk gaji yang dimiliki oleh pegawai tetap.

        // Constructor subclass yang memanggil constructor superclass menggunakan keyword "super" untuk menginisialisasi atribut yang diwarisi dari superclass.
        public PegawaiTetap(String Nama, String IdPegawai, String Posisi, double GajiBulanan) {
            super(Nama, IdPegawai, Posisi);   //Memanggil constructor superclass (Pegawai) untuk mengisi atribut induk (Nama, IdPegawai, Posisi) dari subclass (PegawaiTetap).
            this.GajiBulanan = GajiBulanan;   //Menginisialisasi atribut GajiBulanan milik subclass (PegawaiTetap) dengan nilai yang diberikan saat objek dibuat.
        }

        // Getter method untuk membaca/mendapatkan nilai gaji
        public double getGaji() {   //get method untuk mendapatkan nilai gaji
            return GajiBulanan;  
        }

        public void setGaji(double GajiBulanan) {   //set method untuk mengubah nilai gaji
            this.GajiBulanan = GajiBulanan;   //Mengubah nilai atribut GajiBulanan dengan nilai yang diberikan saat objek dibuat.
        }

        @Override
        public double hitungGaji() {   //Override metode hitungGaji() milik superclass untuk menghitung gaji pegawai tetap.
            return GajiBulanan;   //Mengembalikan nilai gaji bulanan sebagai gaji pegawai tetap.
        }
    }   //Penutup class PegawaiTetap

//subclass menggunakan keyword "extends" dan "super" untuk pegawai harian
class PegawaiHarian extends Pegawai {
    private double UpahPerJam;   //Atribut tambahan untuk upah per jam yang dimiliki oleh pegawai harian.
    private int JumlahJamKerja;   //Atribut tambahan untuk jumlah jam kerja yang dimiliki oleh pegawai harian.

    // Constructor subclass yang memanggil constructor superclass menggunakan keyword "super" untuk menginisialisasi atribut yang diwarisi dari superclass.
    public PegawaiHarian(String Nama, String IdPegawai, String Posisi, double UpahPerJam, int JumlahJamKerja) {
        super(Nama, IdPegawai, Posisi);   //Memanggil constructor superclass (Pegawai) untuk mengisi atribut induk (Nama, IdPegawai, Posisi) dari subclass (PegawaiHarian).
        this.UpahPerJam = UpahPerJam;   //Menginisialisasi atribut UpahPerJam milik subclass (PegawaiHarian) dengan nilai yang diberikan saat objek dibuat.
        this.JumlahJamKerja = JumlahJamKerja;   //Menginisialisasi atribut JumlahJamKerja milik subclass (PegawaiHarian) dengan nilai yang diberikan saat objek dibuat.
    }

    // Getter method untuk membaca/mendapatkan nilai upah per jam dan jumlah jam kerja
    public double getUpahPerJam() {   //get method untuk mendapatkan nilai upah per jam
        return UpahPerJam;   
    }

    public int getJumlahJamKerja() {   //get method untuk mendapatkan nilai jumlah jam kerja
        return JumlahJamKerja; 
    }

    @Override
    public double hitungGaji() {   //Override metode hitungGaji() milik superclass untuk menghitung gaji pegawai harian.
        return UpahPerJam * JumlahJamKerja;   //Mengembalikan hasil perkalian antara upah per jam dan jumlah jam kerja sebagai gaji pegawai harian.
    }
}   //Penutup class PegawaiHarian

//Class utama untuk menjalankan aplikasi pegawai
public class SistemManajemenToko {
    public static void main(String[] args) {   //Method utama yang akan dijalankan saat program dieksekusi.
        // Membuat objek pegawai tetap
        PegawaiTetap pegawaiTetap = new PegawaiTetap("Satria Arkananta", "PT40023021", "Manager", 54500000);   //Membuat objek pegawai tetap dengan nama, ID, posisi, dan gaji bulanan.

        // Membuat objek pegawai harian
        PegawaiHarian pegawaiHarian = new PegawaiHarian("Elvina Bila", "PH40022126", "Kasir", 20000, 180);   //Membuat objek pegawai harian dengan nama, ID, posisi, upah per jam, dan jumlah jam kerja.

        // Menampilkan informasi pegawai tetap
        System.out.println("====================================");   //Menampilkan garis pemisah ke layar
        System.out.println("Informasi Pegawai Tetap:");   //Menampilkan judul informasi pegawai tetap ke layar
        pegawaiTetap.TampilkanInfo();   //Memanggil metode TampilkanInfo() untuk menampilkan informasi pegawai tetap.

        // Menampilkan informasi pegawai harian
        System.out.println("====================================");   //Menampilkan garis pemisah ke layar
        System.out.println("Informasi Pegawai Harian:");   //Menampilkan judul informasi pegawai harian ke layar
        pegawaiHarian.TampilkanInfo();   //Memanggil metode TampilkanInfo() untuk menampilkan informasi pegawai harian.
    }
}   //Penutup class SistemManajemenToko





    