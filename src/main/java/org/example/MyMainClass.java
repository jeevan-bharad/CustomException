package org.example;

import java.util.Scanner;

public class MyMainClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age...!!!");
        int age = sc.nextInt();

        try{
            if(age>=18)
            {
                System.out.println("You can vote my friend");

            }else
            {
                System.out.println("You cant vote mittar");
                throw  new YoungerAgeException("Age is not valid mittar");
            }
        } catch (YoungerAgeException e) {
            e.printStackTrace();
        }


    }

}
