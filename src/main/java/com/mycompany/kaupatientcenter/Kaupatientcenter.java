/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kaupatientcenter;

/**
 *
 * @author lamaalmubarak
 */

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kaupatientcenter {
    

    
     // Enum for Disease Types
    enum DiseaseType {
        eye, ear, heart, skin, general
       
    }


    static class Patient {
        String name;
        int age;
        String id;
        DiseaseType disease;

    
        public Patient(String name, int age, String id, DiseaseType disease) {
            this.name = name;
            this.age = age;
            this.id = id;
            this.disease = disease;
        }

        // Display information
        public void displayInfo() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Disease: " + disease);
        }
    }

    // storing patients
    static class Repository {
        HashMap<String, Patient> patients;

  
        public Repository() {
            patients = new HashMap<>();
        }

        // Add  the repository
        public void add(Patient patient) {
            patients.put(patient.id, patient);
        }

        // Search  by ID
        public Patient search(String id) {
            return patients.get(id);
        }

        // Delete by ID
        public boolean delete(String id) {
            if (patients.containsKey(id)) {
                patients.remove(id);
                return true;
            }
            return false;
        }

        // Edit a patient details
        public void edit(String id, String newName, int newAge, DiseaseType newDisease) {
            Patient patient = patients.get(id);
            if (patient != null) {
                patient.name = newName;
                patient.age = newAge;
                patient.disease = newDisease;
            }
        }

        // Display all patients in the repository
        public void displayAll() {
            for (Patient patient : patients.values()) {
                patient.displayInfo();
                System.out.println("----------------------------");
            }
        }
    }

    
    public static void main(String[] args) {
        Repository repo = new Repository();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("---- KAU Patient Management System ----");
            System.out.println("1. Add Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Delete Patient");
            System.out.println("4. Edit Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  

            switch (choice) {
                case 1:
                    addPatient(sc, repo);
                    break;
                case 2:
                    searchPatient(sc, repo);
                    break;
                case 3:
                    deletePatient(sc, repo);
                    break;
                case 4:
                    editPatient(sc, repo);
                    break;
                case 5:
                    repo.displayAll();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option try again.");
            }
        }
    }

    //  add a patient
    public static void addPatient(Scanner sc, Repository repo) {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        if (repo.search(id) != null) {
            System.out.println("Patient with this ID already exists.");
            return;
        }

                      System.out.print("Enter Name: ");
                       String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();  

                         System.out.println("Select Disease Type:");
        for (int i = 0; i < DiseaseType.values().length; i++) {
            System.out.println(i + 1 + ". " + DiseaseType.values()[i]);
        }
                     System.out.print("Enter choice: ");
        int diseaseChoice = sc.nextInt();
        sc.nextLine();  
                DiseaseType disease = DiseaseType.values()[diseaseChoice - 1];

        Patient newPatient = new Patient(name, age, id, disease);
                        repo.add(newPatient);
        System.out.println("Patient added successfully!");
    }

    // search for a patient
    public static void searchPatient(Scanner sc, Repository repo) {
        System.out.print("Enter Patient ID to search: ");
        String id = sc.nextLine();
                      Patient patient = repo.search(id);
       
                      
                      if (patient != null) {
            System.out.println("Patient Found:");
            patient.displayInfo();
        } else {
            System.out.println("Patient not found.");
        }
    }

    //  delete a patient
    public static void deletePatient(Scanner sc, Repository repo) {
        System.out.print("Enter Patient ID to delete: ");
        String id = sc.nextLine();
                             if (repo.delete(id)) {
                                 System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    //  edit a patient info
    public static void editPatient(Scanner sc, Repository repo) {
        System.out.print("Enter Patient ID to edit: ");
        String id = sc.nextLine();
        Patient patient = repo.search(id);
                         if (patient != null) {
            System.out.print("Enter new Name: ");
                     String newName = sc.nextLine();
                           System.out.print("Enter new Age: ");
            int newAge = sc.nextInt();
                          sc.nextLine();  

            System.out.println("Select new Disease Type:");
            for (int i = 0; i < DiseaseType.values().length; i++) {
                System.out.println(i + 1 + ". " + DiseaseType.values()[i]);
            }
            System.out.print("Enter choice: ");
            int diseaseChoice = sc.nextInt();
            sc.nextLine();  
            DiseaseType newDisease = DiseaseType.values()[diseaseChoice - 1];
       
            repo.edit(id, newName, newAge, newDisease);
                      System.out.println("Patient details updated successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }
}
