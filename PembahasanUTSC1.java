import java.util.Scanner;

public class PembahasanUTSC1 {
    Scanner ns = new Scanner(System.in);
    double gajiPokok, tunjanganTransport, tunjanganMakan;
    public void inputData (){
        System.out.print("Tolong masukkan Gaji Pokok: ");
        gajiPokok = ns.nextDouble();

        System.out.print("Tolong masukkan Tunjangan Transport: ");
        tunjanganTransport = ns.nextDouble();

        System.out.print("Tolong masukkan Tunjangan Makan: ");
        tunjanganMakan = ns.nextDouble();
    }
    public double potonganGajiPokok (double gaji) {
        return gaji * 0.90;
    }
    public double hitungGajiBersih (double x, double y, double z) {
        return x + y + z;
    }
    public double hitungPotonganKesehatan (double gajiPokok){
        return (gajiPokok * 12) - (potonganGajiPokok(gajiPokok) * 12);
    }
    public void tampilkanData (double x){
        System.out.println("Gaji bersih karyawan = " + x);
        if (x <0) {
            System.out.println("Input tidak valid");
        }
        else if (x < 5000000) {
            System.out.println("Pendapatan Rendah");
        }
        else if (x >= 5000000 && x <= 10000000) {
            System.out.println("Pendapatan Sedang");
        }
        else {
            System.out.println("Pendapatan Tinggi");
        }
    }
    public static void main(String[] args) {
        PembahasanUTSC1 obj = new PembahasanUTSC1();
        String ulangi;
        do {
        System.out.println("1. Hitung Gaji Pokok Bulanan");
        System.out.println("2. Hitung Gaji Pokok Tahunan");
        System.out.println("3. Hitung Potongan Kesehatan Setahun");
        System.out.println("Masukkan Pilihan Anda: ");
        int pilihan = obj.ns.nextInt();
        obj.ns.nextLine();
        switch (pilihan) {
            case 1:
                obj.inputData();
                obj.ns.nextLine();
                //obj.gajiPokok = obj.potonganGajiPokok(obj.gajiPokok);
                //obj.tampilkanData(obj.hitungGajiBersih(obj.gajiPokok, obj.tunjanganTransport, obj.tunjanganMakan));
        
                obj.tampilkanData(obj.hitungGajiBersih(obj.potonganGajiPokok(obj.gajiPokok), obj.tunjanganTransport, obj.tunjanganMakan));
                break;
            case 2:
                if (obj.gajiPokok == 0){
                    System.out.println("Data belum tersedia");
                }
                else {
                    double gajiTahunan = 0.0;
                    gajiTahunan = 12 * obj.hitungGajiBersih(obj.gajiPokok, obj.tunjanganMakan, obj.tunjanganTransport);
                    obj.tampilkanData(gajiTahunan);
                }
                break;
            case 3:
                if (obj.gajiPokok == 0){
                    System.out.println("Data belum tersedia");
                }
                else{
                obj.tampilkanData(obj.hitungPotonganKesehatan(obj.gajiPokok));
                }

                break;
        
            default:
                break;
        }
        System.out.println("Apakah Anda ingin mengulang? (y/n): ");
        ulangi = obj.ns.nextLine();
    } while (ulangi.equals("y"));

        
    
    

        
    }

    
}
