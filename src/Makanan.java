public class Makanan {
    String nama;
    double harga;

    public Makanan(String nama,double harga){
        this.nama = nama;
        this.harga = harga;
    }
    public void tampilkanInfo(){
        System.out.println("_ " + nama + " (Rp " + harga + ")");
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public String getNama(){
        return nama;
    }
    public void setHarga(double harga){
        this.harga = harga;
    }
    public double getHarga(){
        return harga;
    }

}
