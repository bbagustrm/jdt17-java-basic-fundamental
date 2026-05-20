package org.indivaragroup.house.floor.dto;

public class Ceramic {
    String nameCeramic;
    String typeCeramic;

    public Ceramic(String nameCeramic, String typeCeramic) {
        this.nameCeramic = nameCeramic;
        this.typeCeramic = typeCeramic;
    }

    // getter
    public String getNameCeramic() {
        return nameCeramic;
    }
    public String getTypeCeramic() {
        return typeCeramic;
    }

    // setter
    public void setNameCeramic(String nameCeramic) {
        this.nameCeramic = nameCeramic;
    }
    public void setTypeCeramic(String typeCeramic) {
        this.typeCeramic = typeCeramic;
    }

}
