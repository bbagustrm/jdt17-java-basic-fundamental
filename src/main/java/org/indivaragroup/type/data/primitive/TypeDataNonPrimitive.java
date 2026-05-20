package org.indivaragroup.type.data.primitive;

public class TypeDataNonPrimitive {

    public void getDataNonPrimitive(){
        byte primitiveByte = 10;
        short primitiveShort = 20;
        int primitiveInt = 30;
        long primitiveLong = 40L;
        float primitiveFloat = 50.0F;
        double primitiveDouble = 60.75;
        char primitiveChar = 'A';
        boolean primitiveBoolean = true;

        Byte wrapperByte = primitiveByte;
        Short wrapperShort = primitiveShort;
        Integer wrapperInt = primitiveInt;
        Long wrapperLong = primitiveLong;
        Float wrapperFloat = primitiveFloat;
        Double wrapperDouble = primitiveDouble;
        Character wrapperChar = primitiveChar;
        Boolean wrapperBoolean = primitiveBoolean;

        System.out.println("byte -> Byte : " + primitiveByte + "/" + wrapperByte);
        System.out.println("short -> Short : " + primitiveShort + "/" + wrapperShort);
        System.out.println("int -> Int : " + primitiveInt + "/" + wrapperInt);
        System.out.println("long -> Long : " + primitiveLong + "/" + wrapperLong);
        System.out.println("float -> Float : " + primitiveFloat + "/" + wrapperFloat);
        System.out.println("double -> Double : " + primitiveDouble + "/" + wrapperDouble);
        System.out.println("char -> Character : " + primitiveChar + "/" + wrapperChar);
        System.out.println("boolean -> Boolean : " + primitiveBoolean + "/" + wrapperBoolean);
    }

}
