package org.indivaragroup.tugas.creditRumah;

public class CreditRumah {
    public void getStatusCredit() {
        int gaji = 7_000_000;
        int umur = 24;
        long hargaRumah = 150_000_000L;
        int lamaTenor = 10; // tahun

        long cicilanPerBulan = hargaRumah / ((long) lamaTenor * 12);
        double batasMaksCicilan = gaji * 0.4; // 40% gaji

        String hasil;

        // Auto REJECTT
        if (umur < 21) {
            hasil = "REJECT - Umur di bawah 21 tahun, pengajuan ditolak.";
        } else if (lamaTenor > 20) {
            hasil = "REJECT - Lama tenor lebih dari 20 tahun, pengajuan ditolak.";
        } else if (cicilanPerBulan > batasMaksCicilan) {
            hasil = "REJECT - Gaji tidak cukup. Cicilan/bulan (Rp " + cicilanPerBulan + ") melebihi 40% gaji (Rp " + (long) batasMaksCicilan + ").";
        }
        // APPROVE: GAJI TINGGI (> 15 juta)
        else if (gaji > 15_000_000) {
            if (cicilanPerBulan <= gaji) {
                hasil = "APPROVE - HIGH VALUE CREDIT. Gaji di atas 15 juta dan cicilan masih dalam batas gaji.";
            } else {
                hasil = "APPROVE DENGAN PERTIMBANGAN - Gaji tinggi tetapi cicilan/bulan melebihi gaji bulanan.";
            }
        }
        // APPROVE: GAJI MENENGAH (7 juta - 14.999.999)
        else if (gaji >= 7_000_000) {
            if (umur > 25) {
                hasil = "APPROVE - Gaji menengah dengan umur di atas 25 tahun.";
            } else if (umur > 21 && umur < 25) {
                hasil = "APPROVE - Gaji menengah dengan umur masuk rentang 22-24 tahun.";
            } else {
                hasil = "APPROVE DENGAN PERTIMBANGAN - Gaji menengah, umur belum masuk ke kriteria.";
            }
        }
        // APPROVE: GAJI RENDAH (< 7 juta)
        else {
            if (cicilanPerBulan >= 15_000_000) {
                hasil = "APPROVE DENGAN PERTIMBANGAN - HIGH RISK CREDIT. Gaji di bawah 7 juta dengan cicilan/bulan minimal 15 juta.";
            } else if (umur > 21 && umur < 25) {
                hasil = "APPROVE - Gaji di bawah 7 juta dengan umur masuk rentang 22-24 tahun.";
            } else {
                hasil = "APPROVE DENGAN PERTIMBANGAN - Gaji rendah, umur belum masuk kriteria spesifik.";
            }
        }

        System.out.println("=== Pengajuan Kredit Rumah ===");
        System.out.println("Gaji          : Rp " + gaji);
        System.out.println("Umur          : " + umur + " tahun");
        System.out.println("Harga rumah   : Rp " + hargaRumah);
        System.out.println("Lama tenor    : " + lamaTenor + " tahun");
        System.out.println("Cicilan/bulan : Rp " + cicilanPerBulan);
        System.out.println();

        System.out.println(hasil);
    }
}
