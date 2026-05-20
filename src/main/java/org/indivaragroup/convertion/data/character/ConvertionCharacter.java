package org.indivaragroup.convertion.data.character;

public class ConvertionCharacter {
    char huruf = 'A';
    char angka = '7';
    char simbol = '#';
    char spasi = ' ';

    public void getWideningCasting(){
        System.out.println("Huruf : " + huruf);
        System.out.println("Angka : " + angka);
        System.out.println("Simbol : " + simbol);
        System.out.println("Spasi : [" + spasi + "]");
    }

    char newline = '\n';
    char tab = '\t';
    char quote = '\'';

    public void getNarrowingCasting(){
        System.out.println("Escape Sequence");
        System.out.println("Baris 1" + newline + "Baris 2");
        System.out.println("Kolom 1" + tab + tab + tab + "Kolom 2");
        System.out.println("Tana Kutip" + quote);
    }
}
