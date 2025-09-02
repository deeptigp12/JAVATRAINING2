package com;


sealed class Human
{   
    public void printName()
    {
        System.out.println("Default");
    }
}

non-sealed class Manish extends Anjali
{
    public void printName()
    {
        System.out.println("Manish Sharma");
    }
}

final class Vartika extends Human
{
    public void printName()
    {
        System.out.println("Vartika Dadheech");
    }
}

sealed class Anjali extends Human permits Manish
{
    public void printName()
    {
        System.out.println("Anjali Sharma");
    }
}

public class Demo2
{
    public static void main(String[] args)
    {   
        Human h1 = new Anjali();
        Human h2 = new Vartika();
        Human h3 = new Manish();
        
        h1.printName();
        h2.printName();
        h3.printName();
    }
}