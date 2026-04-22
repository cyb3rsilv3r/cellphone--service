package com.pluralsight;

import java.util.Scanner;
public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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



    }

    public class CellPhone{

        int serialNumber;
        String model;
        String carrier;
        String phoneNumber;
        String owner;
        // regionGettersSetters
        public int getSerialNumber() {
            return serialNumber;
        }

        public void setSerialNumber(int serialNumber) {
            this.serialNumber = serialNumber;
        }

        public String getModel() {
            return model;
        }

        public void setModel(String model) {
            this.model = model;
        }

        public String getCarrier() {
            return carrier;
        }

        public void setCarrier(String carrier) {
            this.carrier = carrier;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public String getOwner() {
            return owner;
        }

        public void setOwner(String owner) {
            this.owner = owner;
        }
        //endregion
        public CellPhone() {
            serialNumber = 0;
            model = "";
            carrier = "";
            phoneNumber = "";
            owner = "";






    }

    }



    }



