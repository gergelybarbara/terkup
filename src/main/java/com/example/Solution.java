/*
* File: Solution.java
* Author: Gergely Barbara
* Copyright: 2026, Gergely Barbara
* Group: Szoft II-E
* Date: 2026-02-02
* Github: https://github.com/gergelybarbara/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Solution {
    public static void task01() {
        System.out.println("Gergely Barbara, II-E, 2026-02-02");
        System.out.println("Feladat: 0301 Megoldás");

        Scanner sc = new Scanner(System.in);

        System.out.print("Adja meg a kúp sugarát: ");
        String radiusStr = sc.nextLine();
        double radius = Double.parseDouble(radiusStr);

        System.out.print("Adja meg a kúp magasságát: ");
        String heightStr = sc.nextLine();
        double height = Double.parseDouble(heightStr);

        double volume = 1.0/3.0 * Math.pow(radius, 2) * Math.PI * height;
        // System.out.println("Térfogat: " + volume);
        System.out.printf("Térfogat: %20.2f\n", volume);

    }
}
