package com.uts;

import java.util.Scanner;

public class Manusia {
    protected String nama;
    protected int umur;
    protected String gender;
    protected String email;
    private Scanner scan = new Scanner(System.in);

    public Manusia(String parNama, String parEmail, int parUmur, String parGender){
        this.nama = parNama;
        this.email = parEmail;
        this.umur = parUmur;
        this.gender = parGender;
    }

    protected void kegiatan(int i, Scanner scan){
        System.out.println("Manusia sedang berkegiatan");
    }

    public void play(){
        int pilihan;
        Dosen dosen = new Dosen("", "", 0, "");
        Mahasiswa mhs = new Mahasiswa(null, null, 0, null);
        do {
            System.out.println("=== Pilih Kategori ===");
            System.out.println("Kategori: ");
            System.out.println("1. Dosen");
            System.out.println("2. Mahasiswa");
            System.out.println("3. Keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = scan.nextInt();
            System.out.println();
            
            switch (pilihan) {
                case 1:
                    dosen.playDosen(scan);               
                    break;
                case 2: 
                    mhs.playMahasiswa(scan);
                case 3: 
                    break;
                default:
                    System.out.println("");
                    break;
            }
            
        } while (pilihan != 3);

        scan.close();
    }
}
