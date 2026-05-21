package org.indivaragroup.operator.unaryOperator;

public class UnaryOperator {
    public void getUnaryOperator(){
        int a = 5;
        System.out.println(++a); // -> 6
        System.out.println(a++); // -> 6
        System.out.println(a); // -> 7

        int b = 7;
        System.out.println(--b); // -> 6
        System.out.println(b--); // -> 6
        System.out.println(b); // -> 5

        int c = -a;

        System.out.println(c);

        boolean isActive = true;
        System.out.println(!isActive); // -> false
    }
}
