package org.indivaragroup.type.data.array;

public class TypeDataArray {
    public void getDataArray(){
        int [][]data = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        int value = data[1][2];
        System.out.println("hasil deklarasi array = " + value);

        // alternatif deklarasi
        int[][] matrix = new int[2][3];
        matrix[0][0] = 10;
        matrix[0][1] = 20;
        matrix[0][2] = 30;

        System.out.println("hasil alternatif deklarasi = " + matrix[0][0]);

    }
}
