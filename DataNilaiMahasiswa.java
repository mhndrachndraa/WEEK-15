import java.util.Scanner;

public class DataNilaiMahasiswa{
    static Scanner input = new Scanner(System.in);
    static String[] namaMhs = new String[3];
    static int[] nilaiMhs = new int[3];
    static boolean dataSudahAda = false;

    public static void MasukanData(){
        System.out.println("Input Data Mahasiswa =");
        for (int x = 0; x < 3; x++) {
            System.out.println("Masukan Nama Mahasiswa "+ (x+1)+ ": ");
            namaMhs[x] = input.next();
            System.out.println("Masukan Nilai Akhir : ");
            nilaiMhs[x] = input.nextInt();
        }
        dataSudahAda = true;
        System.out.println("Data Berhasil Disimpan!");
    }
    public static void tampilkanData(){
        System.out.println("Lihat Data Mahasiswa =");
        if(dataSudahAda == false){
            System.out.println("data kosong");
        }else{
            for (int x = 0; x < 3; x++) {
                System.out.println((x+1)+". "+ namaMhs[x]+ ", Nilai : " + nilaiMhs[x]);
            }
        }
    }
    public static void hitungKelulusanMahasiswa(){
        System.out.println ("laporan kelulusan mahasiswa");
        int lulus = 0;
        int tidakLulus = 0;
        
        if(dataSudahAda == false){
            System.out.println("data kosong, masukan data dulu di menu 1");
        }else {
            for (int x = 0; x < 3; x++){
                if (nilaiMhs[x] >= 60){
                    System.out.println("" + namaMhs[x] + " = LULUS");
                } else {
                    System.out.println("" + namaMhs[x] + " = TIDAK LULUS");
                }
                System.out.println("Total Lulus : " + lulus);
                System.out.println("Total Tidak Lulus : " + tidakLulus);
                
            }
        }
    
    }
    public static void main(String[] args) {
        String ulang = "ya";
        int pilihan = 0;
        DataNilaiMahasiswa obj = new DataNilaiMahasiswa();
        
        
        while (ulang.equalsIgnoreCase("ya")){
            System.out.println("MENU UTAMA MAHASISWA");
            System.out.println("1. Input Data ");
            System.out.println("2. Lihat Data");
            System.out.println("3. Hitung Kelulusan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            pilihan = obj.input.nextInt();

            switch (pilihan){
                case 1:
                    obj.MasukanData();
                    break;
                case 2:
                    obj.tampilkanData();
                    break;
                case 3:
                    obj.hitungKelulusanMahasiswa();
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan program ini.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih antara 1-4.");
            }
            System.out.print("Apakah Anda ingin kembali ke menu utama? (ya/tidak): ");
            ulang = input.next();
        }
        System.out.println("Terima kasih telah menggunakan program ini.");
    }


}