package org.indivaragroup.tugas.tugasIf;

public class TugasIf {
    // menentukan kelulusan
    // 3 variable
    // nilai, tugas, nilai ujian, nilai absensi
    // jika rata rata nilai
    // > 90, print apresiasi
    // > 75, print selamat anda lulus
    // > 65, harus mengikuti remedial
    // < 65, ulang tahun depan

    public String getKelulusan(int nilai, int tugas, int absensi){
        int average = (nilai + tugas + absensi) / 3;

        if(average >= 90) { return average + ", Apresiasi"; }
        if(average >= 75) { return average + ", Selamat Lulus"; }
        if(average >= 65) { return average + ", Harus Remedial"; }

        return average + ", Ulang tahun Depan";
    }

}
