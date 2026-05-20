package org.indivaragroup.house.floor.service;

import org.indivaragroup.house.floor.dto.Ceramic;

public class CheckCeramicMaterial {

    public void getCheckCeramicMarmer(){
        Ceramic ceramic1 = new Ceramic("KERAMIK-1", "Marmer");

        if(ceramic1.getTypeCeramic().equals("Marmer")){
            System.out.println("Ini betul betul Marmer");
        }else {
            System.out.println("Bukan Marmer nih");
        }
    }

    public void getCheckCeramicBatu(){
        Ceramic ceramic2 = new Ceramic("KERAMIK-2", "BaTu");
        if(ceramic2.getTypeCeramic().equalsIgnoreCase("Batu")){
            System.out.println("Ini betul betul batu");
        }else {
            System.out.println("Bukan Batu nih");
        }
    }
}
