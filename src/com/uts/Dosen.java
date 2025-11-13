package com.uts;

import java.util.ArrayList;
import java.util.Scanner;

public class Dosen extends Manusia {
    private int NIDN;
    private String mtKuliah;
    private int lamaMengajar;
    private ArrayList<Dosen> dosens = new ArrayList<Dosen>();

    // constructor
    public Dosen(String parNama, String parEmail, int parUmur, String Gender){
        super(parNama, parEmail, parUmur, Gender);
    }

    // enkapsulasi
    // overloading
    private void set(String parMK){
        this.mtKuliah = parMK;
    }

    // enkapsulasi
    // overloading
    private void set(int parLMMengjar){
        this.lamaMengajar = parLMMengjar;
    }

    // enkapsulasi
    private void setNIDN(int parNIDN){
        this.NIDN = parNIDN;
    }

    private void getInfo(int i){
        System.out.println("Nama            : " + dosens.get(i).nama);
        System.out.println("Email           : " + dosens.get(i).email);
        System.out.println("Umur            : " + dosens.get(i).umur);
        System.out.println("Gender          : " + dosens.get(i).gender);
        System.out.println("NIDN            : " + dosens.get(i).NIDN);
        System.out.println("Mata Kuliah     : " + dosens.get(i).mtKuliah);
        System.out.println("Lama Jabatan    : " + dosens.get(i).lamaMengajar + " tahun");
    }

    private void initialData(){
        dosens.clear();

        Dosen dosen = new Dosen("Supraman", "supra@gmail.com", 42, "Laki-laki");
        dosen.set("Basis Data");
        dosen.setNIDN(151256);
        dosen.set(20);
        
        dosens.add(0, dosen);


        dosen = new Dosen("Laras", "laras@gmail.com", 35, "Perempuan");
        dosen.set("Desain Web");
        dosen.setNIDN(151257);
        dosen.set(10);

        dosens.add(1, dosen);


        dosen = new Dosen("Darius", "darius@gmail.com", 48, "Laki-laki");
        dosen.set("Pemrograman Berorientasi Objek");
        dosen.setNIDN(151258);
        dosen.set(24);

        dosens.add(2, dosen);
    }

    private void listDosen(Scanner scan){
        int pilihan;
        
        int j;
        do {
            int i = 0;
            j = 0;
            System.out.println("=== List Dosen ===");

            while (i < dosens.size()) {
                j++;
                System.out.println(j + "." + dosens.get(i).nama);
                i++;
            }

            System.out.println(j + 1 + ".Keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = scan.nextInt();
            System.out.println();

            if (pilihan != j + 1 && (pilihan > 0 && pilihan < j+1)){
                kegiatan(pilihan - 1, scan);
            }else if(pilihan > j + 1 || pilihan < 1){
                System.out.println("Pilihan tidak valid");
            }

            

            
        } while (pilihan != j+1);
    }

    // overloading
    private void kegiatan(int i, String kegiatan){
        System.out.println(dosens.get(i).nama + " sedang " + kegiatan + "!");
    }

    @Override
    protected void kegiatan(int i, Scanner scan){
        int pilihan;

        do {
            System.out.println("=========== " + dosens.get(i).nama + " ============");
            this.getInfo(i);
            System.out.println("================================");
            System.out.println("Kegiatan : ");
            System.out.println("1. Bekerja");
            System.out.println("2. Mengajar");
            System.out.println("3. Istirahat");
            System.out.println("4. Tidur");
            System.out.println("5. keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = scan.nextInt();

            switch (pilihan) {
                case 1:
                    kegiatan(i, "Bekerja");
                    break;
                case 2:
                    kegiatan(i, "Mengajar");
                    break;
                case 3:
                    kegiatan(i, "Istirahat");
                    break;
                case 4:
                    kegiatan(i, "Tidur");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
                    break;
            }
            System.out.println();
        } while (pilihan != 5);


    }

    public void playDosen(Scanner scan){
        this.initialData();
        int pilihan;
        
        do {
            System.out.println("=== Dosen ===");
            System.out.println("Menu: ");
            System.out.println("1. List dosen");
            System.out.println("2. Keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = scan.nextInt();
            System.out.println();

            switch (pilihan) {
                case 1:
                    this.listDosen(scan);
                    break;
                case 2: 
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
                    break;
            }

            
        } while (pilihan != 2);

    }
}
