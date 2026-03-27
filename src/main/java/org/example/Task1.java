package org.example;

public class Task1 {
}

public class Person{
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

public String getName() {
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
    }else{
        System.out.println("Cannot be ne" +
                "gative");
    }
}

public void increaseAge(){
    this.age++;
}
public boolean isAdult(){
    return this.age>=18;
}

@Override
    public String toString(){
    return "Name: " + this.name + ", Age: " + this.age;
}














}
