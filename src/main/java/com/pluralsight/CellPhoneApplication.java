package com.pluralsight;

import java.util.Scanner;
public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CellPhone testPhone = new CellPhone();

        System.out.println("What is the serial number? :");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.println("What model is the phone? :");
        String model = scanner.nextLine();

        System.out.println("Who is the carrier? :");
        String carrier = scanner.nextLine();

        System.out.println(" What is the phone number? :");
        String phoneNumber = scanner.nextLine();

        System.out.println("Who is the owner of the phone? :");
        String owner = scanner.nextLine();

        testPhone.setSerialNumber(serialNumber);
        testPhone.setModel(model);
        testPhone.setCarrier(carrier);
        testPhone.setPhoneNumber(phoneNumber);
        testPhone.setOwner(owner);

        System.out.println(serialNumber);
        System.out.println(model);
        System.out.println(carrier);
        System.out.println(phoneNumber);
        System.out.println(owner);



        //Exercise 2 begins here
        CellPhone phone1 = new CellPhone();
        CellPhone phone2 = new CellPhone();

        phone1.setOwner("Dave");
        phone2.setOwner("Silver");

        display(phone1);
        display(phone2);

        phone1.dial(phone2.getPhoneNumber());
        phone2.dial(phone1.getPhoneNumber());
    }//END OF MAIN

    public static void display(CellPhone phone){
        String carrier;
        String phoneNumber;
        String owner;
        System.out.println("Owner: " + phone.getOwner() );
        System.out.println("Phone Number: "+ phone.getPhoneNumber());
        System.out.println("Carrier: " + phone.getCarrier());
    }
    }//END OF PUBLIC CLASS CELLPHONE


