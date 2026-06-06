package day52_generics_enums.enums;

public enum ProjectsStatius {


    NEW("New"),
    CANCELED("Cancel"),
    ONHOLD("on_hold"),
            FINAL("final"),
    ;
private final String value;
    ProjectsStatius(String value){


        this.value = value;
    }

    public boolean getValue() {
        return false;
    }
}
