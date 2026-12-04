package com.trackertugas;

public class Tugas {
    private String kodeMatkul;
    private String judulTugas;
    private String kategori;
    private String deadline;
    private String prioritas;
    private String status;

    public Tugas(String kodeMatkul, String judulTugas, String kategori,
                 String deadline, String prioritas, String status) {
        this.kodeMatkul = kodeMatkul;
        this.judulTugas = judulTugas;
        this.kategori = kategori;
        this.deadline = deadline;
        this.prioritas = prioritas;
        this.status = status;
    }

    public String getKodeMatkul() {
        return kodeMatkul;
    }

    public void setKodeMatkul(String kodeMatkul) {
        this.kodeMatkul = kodeMatkul;
    }

    public String getJudulTugas() {
        return judulTugas;
    }

    public void setJudulTugas(String judulTugas) {
        this.judulTugas = judulTugas;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getPrioritas() {
        return prioritas;
    }

    public void setPrioritas(String prioritas) {
        this.prioritas = prioritas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
