package com.java.DesignPattern.SingleDesignPattern;

public class SingletonClass {
    private static SingletonClass singletonInstance = new SingletonClass();
    // since its staic only one time its loaded in the memory, multiple time creating it is notpossible
    //eager loading
    private SingletonClass(){

    }

    public static SingletonClass getInstance(){
        return singletonInstance;
    }

    public void simpleMethod() {
        System.out.println("hashcode of singleton object" + singletonInstance);
    }

    // create private staic variable so that it gets memory only once.
    // create private constructor
    // and create only getter no setter

}
