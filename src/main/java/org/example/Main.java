package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
    }
}

public class Person {
    private String name;
    private int age;

    public Person(String name){
        this.name = name;
        this.age = 0;
    }
    public Person(String name, int age){
        this.name = name;
        if(age>=0){
            this.age = age;
        }else{
            this.age = 0;
        }
    }





    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        if(age>=0){
            this.age = age;
        }else {
            System.out.println("Age canot be negative");
        }
    }
    public void increaseAge(){
        this.age++;

    }

    public boolean isAdult(){
        return this.age >=18;
    }

    @Override
    public String toString(){
        return "Name: " + this.name + ", Age: " + this.age;
    }



}