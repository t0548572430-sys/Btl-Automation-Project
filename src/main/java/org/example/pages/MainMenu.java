package org.example.pages;

public enum MainMenu {
    ZCHUYOT("מיצוי זכויות"),
    KITZBAOT("קצבאות והטבות"),
    DMEI_BITUACH("דמי ביטוח"),
    SHIRUTEM("יצירת קשר");


    private final String menuName;

    MainMenu(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuName() {
        return menuName;
    }
}