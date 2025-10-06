package org.example;

public class Main {
    public @interface RequestForEnhancement{
    int id();
    String synopsis();
    String engineer() default "[unassigned]";
    String date() default "[unknown]";
    }
    public static void main(String[] args) {

    }
}