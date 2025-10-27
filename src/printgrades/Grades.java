/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author OluwadamilareAkande
 */
enum Grades {
    A_PLUS("A+"),
    A("A"),
    B_PLUS("B+"),
    C("C");

    private final String displayName;

    Grades(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
