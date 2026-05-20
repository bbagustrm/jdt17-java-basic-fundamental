package org.indivaragroup;

import org.indivaragroup.calculation.registration.identity.CalculationRegistrationIdentity;
import org.indivaragroup.calculation.report.students.service.ScoringStudents;
import org.indivaragroup.convertion.data.number.ConvertionNumber;
import org.indivaragroup.convertion.data.character.ConvertionCharacter;
import org.indivaragroup.type.data.array.TypeDataArray;
import org.indivaragroup.type.data.primitive.TypeDataNonPrimitive;
import org.indivaragroup.movie.service.MyFavoritePlayList;
import org.indivaragroup.house.floor.service.CheckCeramicMaterial;

public class Main {

    public static void main(String[] args) {

        // 1. keramik

        CheckCeramicMaterial checkCeramicMaterial = new CheckCeramicMaterial();
        checkCeramicMaterial.getCheckCeramicMarmer();
        checkCeramicMaterial.getCheckCeramicBatu();

        System.out.println();
        System.out.println();
        System.out.println();

        // 2. ktp
        CalculationRegistrationIdentity calculationRegistrationIdentity = new CalculationRegistrationIdentity();
        calculationRegistrationIdentity.getCalculation();

        System.out.println();
        System.out.println();
        System.out.println();

        // 3. scoring student
        ScoringStudents scoringStudents = new ScoringStudents();

        scoringStudents.getScoring();

        System.out.println();
        System.out.println();
        System.out.println();

        // 4. narrowing / casting data number
        ConvertionNumber convertionNumber = new ConvertionNumber();
        convertionNumber.getWideningCasting();
        convertionNumber.getNarrowingCasting();

        System.out.println();

        ConvertionCharacter convertionCharacter = new ConvertionCharacter();
        convertionCharacter.getWideningCasting();
        convertionCharacter.getNarrowingCasting();

        System.out.println();
        System.out.println();
        System.out.println();

        // 5. primitive data
        TypeDataNonPrimitive typeDataNonPrimitive = new TypeDataNonPrimitive();
        typeDataNonPrimitive.getDataNonPrimitive();

        System.out.println();
        System.out.println();
        System.out.println();

        // 6. type data array

        TypeDataArray typeDataArray = new TypeDataArray();
        typeDataArray.getDataArray();

        System.out.println();
        System.out.println();
        System.out.println();

        // 7. type data array
        MyFavoritePlayList myFavoritePlayList = new MyFavoritePlayList();
        myFavoritePlayList.getMyPlayList();

        System.out.println();
        System.out.println();
        System.out.println();

        // 8. to do activity

    }
}