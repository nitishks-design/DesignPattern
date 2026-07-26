package com.java.DesignPattern.SingleDesignPattern;

import com.java.DesignPattern.AbstractFactory.Teacher;

public class MainClass {
    public static void main(String[] args){

        SingletonClass singletonObject = SingletonClass.getInstance();
        singletonObject.simpleMethod();

        SingletonClass singletonObject2 = SingletonClass.getInstance();
        singletonObject2.simpleMethod();

        Teacher teacher = new Teacher();
        System.out.println(teacher);

        Teacher teacher1 = new Teacher();
        System.out.println(teacher);
    }

    /*
    this pattern involves a single class whihc is responsible to create an object while making sure that only
    single object gets created
    this class porvides a way to access its only object which can be accessed directly
    without the need to instantite the object of the class.

     */
}
