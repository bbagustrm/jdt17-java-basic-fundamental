package org.indivaragroup.operator.booleanOperator;

public class BooleanOperator {
    public void getBooleanOperator() {
        boolean a = true;
        boolean b = false;

        System.out.println(a && b);
        System.out.println(a && a);
        System.out.println(a || b);
        System.out.println(a || a);
        System.out.println(!b);
        System.out.println(!true);

    }
}
