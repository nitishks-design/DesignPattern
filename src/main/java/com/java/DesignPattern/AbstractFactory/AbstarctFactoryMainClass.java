package com.java.DesignPattern.AbstractFactory;

public class AbstarctFactoryMainClass {

    public static void main(String[] args){
        AbstractFactory abstractFactory = AbstractFactoryProducer.getProfession(true);
        Profession eng = abstractFactory.getProfession("Engineer");
        eng.print();
    }

    /*
    factory of factories , abstract factroy lets you return factory of classes,
    also known as kit.

    steps :
    create main class which call factory of factory class.
    Factory of factory/ Factory producer creates instance of factory class.
    factory class returns required class instance.
     */
}
