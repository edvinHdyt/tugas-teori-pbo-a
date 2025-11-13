package com.uts;

import java.util.ArrayList;
import java.util.Scanner;

public class Mahasiswa extends Manusia {
    private String NPM;
    private String mataKuliah;
    private String kelas;
    private int angkatan;
    private ArrayList<Mahasiswa> mahasiswas = new ArrayList<Mahasiswa>();

    // constructor
    public Mahasiswa(String parNama, String parEmail, int parUmur, String Gender){
        super(parNama, parEmail, parUmur, Gender);
    }

    // overloading
    private void set(String parNpm){
        this.NPM = parNpm;
    }

    private void setMataKuliah(String parMK){
        this.mataKuliah = parMK;
    }

    private void setKelas(String parKelas){
        this.kelas = parKelas;
    }

    // overloading
    private void set(int parAngkatan){
        this.angkatan = parAngkatan;
    }

    private void getInfo(int i){
        System.out.println("Nama            : " + mahasiswas.get(i).nama);
        System.out.println("Email           : " + mahasiswas.get(i).email);
        System.out.println("Umur            : " + mahasiswas.get(i).umur);
        System.out.println("Gender          : " + mahasiswas.get(i).gender);
        System.out.println("NPM             : " + mahasiswas.get(i).NPM);
        System.out.println("Mata Kuliah     : " + mahasiswas.get(i).mataKuliah);
        System.out.println("Kelas           : " + mahasiswas.get(i).kelas);
        System.out.println("Angkatan        : " + mahasiswas.get(i).angkatan);
    }

    private void initialData(){
        Mahasiswa mhs = new Mahasiswa("Paul", "paul@gmail.com", 21, "Laki-laki");
        mhs.set( "4524210001");
        mhs.setMataKuliah("Basis Data");
        mhs.setKelas("B");
        mhs.set(2024);

        mahasiswas.add(0, mhs);

        mhs = new Mahasiswa("Julia", "julia243@gmail.com", 22, "Perempuan");
        mhs.set( "4524210002");
        mhs.setMataKuliah("Desain Web");
        mhs.setKelas("A");
        mhs.set(2024);

        mahasiswas.add(1, mhs);

        mhs = new Mahasiswa("Robert", "Robert@gmail.com", 23, "Laki-laki");
        mhs.set( "4522210003");
        mhs.setMataKuliah("Pemrograman Berorientasi Objek");
        mhs.setKelas("A");
        mhs.set(2022);

        mahasiswas.add(2, mhs);
    }

    private void kegiatan(int i, String kegiatan){
        System.out.println(mahasiswas.get(i).nama + " sedang " + kegiatan + "!");
    }


    @Override
    protected void kegiatan(int i, Scanner sc){
        int pilihan;

        do {
            System.out.println("=========== " + mahasiswas.get(i).nama + " ============");
            this.getInfo(i);
            System.out.println("================================");
            System.out.println("Kegiatan : ");
            System.out.println("1. Kuliah");
            System.out.println("2. Belajar");
            System.out.println("3. Bermain");
            System.out.println("4. Tidur");
            System.out.println("5. keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    kegiatan(i, "Kuliah");
                    break;
                case 2:
                    kegiatan(i, "Belajar");
                    break;
                case 3:
                    kegiatan(i, "Bermain");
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

    private void listMahasiswa(Scanner sc){
        int j, pilihan;
        
        do {
            int i = 0;
            j = 0;
            
            System.out.println("=== List Mahasiswa ===");
            while (i < mahasiswas.size()) {
                j++;
                System.out.println(j + "." + mahasiswas.get(i).nama);
                i++;
            }
            System.out.println(j + 1 + ".Keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = sc.nextInt();
            
            System.out.println();
            if (pilihan != j+1 && (pilihan > 0 && pilihan < j+1)){
                this.kegiatan(pilihan - 1, sc);
            }else if (pilihan > j+1 || pilihan < 1){
                System.out.println("Pilihan tidak valid");
            }

       } while (pilihan != j+1);
    }


    public void playMahasiswa(Scanner sc){
        this.initialData();
        int pilihan;

        do {
            System.out.println("=== Mahasiswa ===");
            System.out.println("1. List Mahasiswa");
            System.out.println("2. Keluar");
            System.out.print("Masukan pilihan anda: ");
            pilihan = sc.nextInt();
            System.out.println();
            
            switch (pilihan) {
                case 1:
                    this.listMahasiswa(sc);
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
