package io.github.Ahibba12345;

import io.github.Ahibba12345.dmvinfo.passenger.ford.FordModels;
import io.github.Ahibba12345.dmvinfo.passenger.ford.Models;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        FordModels vehicle = new FordModels (
                "LHMNUK",
                2018,
                Models.F150
        );
        System.out.println(vehicle);
    }
}