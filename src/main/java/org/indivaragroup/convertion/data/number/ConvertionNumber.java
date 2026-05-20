package org.indivaragroup.convertion.data.number;

public class ConvertionNumber {

    byte byteValue = 10;
    int intValue = byteValue;
    double doubleValue = intValue;

    public void getWideningCasting(){
        System.out.println("Widening Casting:");
        System.out.println("byte -> int = " + intValue);
        System.out.println("int -> double = " + doubleValue);
    }

    double nilaiDouble = 130.78;
    int nilaiInt = (int) nilaiDouble;
    byte nilaiByte= (byte) nilaiInt;

    public void getNarrowingCasting(){
        System.out.println("Narrowing Casting:");
        System.out.println("double -> int = " + nilaiInt);
        System.out.println("int -> byte = " + nilaiByte);
    }

}
