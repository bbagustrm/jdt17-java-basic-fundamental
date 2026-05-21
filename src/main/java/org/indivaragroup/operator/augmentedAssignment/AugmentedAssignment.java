package org.indivaragroup.operator.augmentedAssignment;

public class AugmentedAssignment {
    public void getAugmentedAssignment(){
        int a = 10;

        a += 5; // a = 15
        a -= 9; // a = 6
        a *= 3; // a = 18
        a /= 6; // a = 3

        int b = 20;
        b %= 3; // b = 2

        System.out.println("Nilai hasil Augmented Assignment = " + a + ", " + b);
    }

}
