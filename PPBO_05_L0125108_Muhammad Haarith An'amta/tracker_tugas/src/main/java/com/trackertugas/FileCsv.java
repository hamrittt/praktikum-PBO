package com.trackertugas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileCsv {
    private final String namaFile = "data_tugas.csv";

    public boolean simpanData(ArrayList<Tugas> daftarTugas) {
        // File I/O: menulis data tugas ke file CSV.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            for (int i = 0; i < daftarTugas.size(); i++) {
                Tugas tugas = daftarTugas.get(i);
                String[] data = {
                    tugas.getKodeMatkul(), tugas.getJudulTugas(), tugas.getKategori(),
                    tugas.getDeadline(), tugas.getPrioritas(), tugas.getStatus()
                };
                String[] dataBersih = new String[data.length];

                for (int j = 0; j < data.length; j++) {
                    if (data[j] == null || data[j].trim().isEmpty()) {
                        throw new IllegalArgumentException("Data tugas tidak boleh kosong.");
                    }

                    // String Operation: merapikan spasi, huruf, dan koma pada data.
                    dataBersih[j] = data[j].trim().replace(",", ";");
                }
                dataBersih[0] = dataBersih[0].toUpperCase();
                dataBersih[2] = dataBersih[2].toUpperCase();
                dataBersih[4] = dataBersih[4].toUpperCase();
                dataBersih[5] = dataBersih[5].toUpperCase();

                writer.write(String.join(",", dataBersih));
                writer.newLine();
            }
        } catch (IOException e) {
            // Exception: menangani kesalahan saat menulis file.
            System.out.println("Gagal menyimpan data: " + e.getMessage());
            return false;
        } catch (IllegalArgumentException e) {
            // Exception: menangani data yang kosong.
            System.out.println("Data tidak valid: " + e.getMessage());
            return false;
        }
        return true;
    }

    public ArrayList<Tugas> bacaData() {
        ArrayList<Tugas> daftarTugas = new ArrayList<>();

        // File I/O: membaca data tugas dari file CSV.
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                // String Operation: memisahkan kolom CSV berdasarkan koma.
                String[] data = baris.split(",", -1);
                if (data.length != 6) {
                    continue;
                }

                try {
                    String[] dataBersih = new String[data.length];
                    for (int i = 0; i < data.length; i++) {
                        dataBersih[i] = data[i].trim();
                        if (dataBersih[i].isEmpty()) {
                            throw new IllegalArgumentException("Data tugas tidak boleh kosong.");
                        }
                    }
                    daftarTugas.add(new Tugas(
                        dataBersih[0], dataBersih[1], dataBersih[2],
                        dataBersih[3], dataBersih[4], dataBersih[5]
                    ));
                } catch (IllegalArgumentException e) {
                    // Exception: melewati baris dengan data yang kosong.
                    System.out.println("Baris dilewati: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            // Exception: menangani kesalahan saat membaca file.
            System.out.println("Gagal membaca data: " + e.getMessage());
        }

        return daftarTugas;
    }
}
