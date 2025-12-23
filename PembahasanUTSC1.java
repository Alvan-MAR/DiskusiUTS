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
    public float potonganGajiPokok (float gaji) {
        return gaji * 0.90f;
    }
    public double hitungGajiBersih (double x, double y, double z) {
        return x + y + z;
    }
    public void tampilkanData (double x){
        System.out.println("Gaji bersih karyawan = " + x);
    }
    public static void main(String[] args) {
        PembahasanUTSC1 obj = new PembahasanUTSC1();
        obj.inputData();
        obj.gajiPokok = obj.potonganGajiPokok(900000f);
        
        obj.tampilkanData(obj.hitungGajiBersih(obj.gajiPokok, obj.tunjanganTransport, obj.tunjanganMakan));

        
    }

    
}
