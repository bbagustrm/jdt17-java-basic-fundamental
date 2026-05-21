package org.indivaragroup.tugas.Parkir;

public class ParkirApp {

//    parkir
//
//2 kendaraan -> motor, mobil
//
//    start end menggunakan
//
//    motor -> 1 jam pertama 5000 , > 1 jam 3000, Harga max -> 30.000
//    mobil -> 1 jam pertama 8000 , > 1 jam 5000, Harga max -> 50.000

    public void getHargaParkir(){
        String kendaraan = "motor";
        int start = 1;
        int end = 2;


        // DURATION
        int duration;

        if(start == end){
            duration = 1;
        }else if(start > end){
            duration = ((end + start) - 24) + end;
        } else{
            duration = end - start;
        }

        System.out.println("Duration : " + duration);


        // HARGA
        int cost = 0;
        int maxPriceMotor = 30_000;
        int maxPriceMobil = 50_000;

        if(kendaraan == "motor"){
            cost = (duration * 3000) + 2000;
            if (cost > maxPriceMotor) {
                cost = maxPriceMotor;
            }
            System.out.println("Kendaraan motor cost: " + cost);
        } else if (kendaraan == "mobil") {
            cost = (duration * 5000) + 3000;
            if (cost > maxPriceMobil){
                cost = maxPriceMobil;
            }
            System.out.println("Kendaraan mobil cost: " + cost);
        } else {
            System.out.println("Tidak usah bayar");
        }

    };




}
