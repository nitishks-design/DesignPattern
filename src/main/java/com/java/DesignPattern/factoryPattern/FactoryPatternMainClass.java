package com.java.DesignPattern.factoryPattern;

public class FactoryPatternMainClass {
    public static void main(String[] args){
        ProfessionFactory professionFactory = new ProfessionFactory();
        Profession prof = professionFactory.getProfession("Engineer");
        prof.print();
    }

    // also called as virtual construtor .
    /* design a interface implementing those interfaces in a way such that
    depending on number of types of input
    and that particular class is being called from the input/ types of parameters.
    that object os returned and you can perform operation over it

     */
}
