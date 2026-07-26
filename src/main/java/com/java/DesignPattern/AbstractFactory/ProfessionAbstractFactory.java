package com.java.DesignPattern.AbstractFactory;

public class ProfessionAbstractFactory extends AbstractFactory {
    @Override
    public Profession getProfession(String profession){
        if (profession == null){
            return null;
        } else if (profession.equalsIgnoreCase("Engineer")) {
            return new Engineer();
        }else if (profession.equalsIgnoreCase("Teacher")){
            return new Teacher();
        }
        return null;
    }
}
