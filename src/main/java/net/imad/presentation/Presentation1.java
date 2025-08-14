package net.imad.presentation;

import net.imad.dao.DaoImpl;
import net.imad.metier.MetierImpl;

public class Presentation1 {
    public static void main(String[] args) {
        DaoImpl d = new DaoImpl();
        MetierImpl metier = new MetierImpl(d);
        System.out.println("RES= " + metier.calcul());
    }
}
