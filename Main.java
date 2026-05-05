public class Main {
    public static void main(String[] args) {
        DatabaseManager db = new DatabaseManager();
        
        System.out.println("Memulai aplikasi TobaSatset...");
        
        // Nampilin data awal yang udah kita bikin di pgAdmin
        db.tampilkanSemuaPaket();
        
        // Nyoba masukin data baru lewat kode Java
        System.out.println("Menambahkan paket baru dari sistem...");
        db.tambahPaket("Tur Budaya Desa Tomok", 1, 350000.00);
        
        // Nampilin lagi buat ngecek datanya udah masuk atau belum
        db.tampilkanSemuaPaket();
    }
}