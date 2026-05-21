package org.indivaragroup.operator.instanceOf;

public class InstanceOf {
    public void getInstanceOf(){
        Object value = "Halo";

        if(value instanceof String){
            System.out.printf("value merupakan String");
        }else if(value instanceof Integer){
            System.out.printf("value merupakan Integer");
        }else{
            System.out.println("ini apa sih");
        }
    }
}
