package org.indivaragroup.operator.bitwiseOperator;

public class BitwiseOperator {
    public void getBitwiseOperator() {
        int a = 5;
        int b = 3;

        System.out.println(a & b);
        System.out.println(a | b);
        System.out.println(a ^ b);
        System.out.println(-a);
        System.out.println(a << 1);
        System.out.println(a >> 1);
    }
}
