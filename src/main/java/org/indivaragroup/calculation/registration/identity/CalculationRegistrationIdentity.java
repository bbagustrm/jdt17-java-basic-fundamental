package org.indivaragroup.calculation.registration.identity;

public class CalculationRegistrationIdentity {
    public void getCalculation(){
        int uang = 10_000;

        if(uang == 10_000){
            // buat ktp
            System.out.println("harus buat KTP");
            uang -= 5_000;
        }else{
            System.out.println("ngapain ya");
        }

        System.out.println("total uang " + uang);

    }
}
