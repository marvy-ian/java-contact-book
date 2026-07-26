package com.contactbook;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based entry point for the Contact Book application.
 * Presents a simple text menu and delegates all logic to ContactManager.
 */
public class Main {

    private static final String DATA_FILE = "contacts.csv";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ContactManager manager = new ContactManager(new ContactRepository(DATA_FILE));

        System.out.println("=====================================");
        System.out.println("        CONTACT BOOK  (v1.0)");
        System.out.println("=====================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addContact(manager);
                case "2" -> viewAllContacts(manager);
                case "3" -> searchContacts(manager);
                case "4" -> updateContact(manager);
                case "5" -> deleteContact(manager);
                case "6" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose 1-6.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("-------------------------------------");
        System.out.println("1. Add Contact");
        System.out.println("2. View All Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. Update Contact");
        System.out.println("5. Delete Contact");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addContact(ContactManager manager) {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty. Contact not added.");
            return;
        }

        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();

        boolean added = manager.addContact(new Contact(name, phone, email, address));
        if (added) {
            System.out.println("Contact added successfully.");
        } else {
            System.out.println("A contact with that name and phone already exists.");
        }
    }

    private static void viewAllContacts(ContactManager manager) {
        List<Contact> all = manager.getAllContacts();
        if (all.isEmpty()) {
            System.out.println("No contacts saved yet.");
            return;
        }

        System.out.println();
        System.out.println("Total contacts: " + all.size());
        System.out.println("=====================================");
        for (Contact c : all) {
            System.out.println(c);
            System.out.println("-------------------------------------");
        }
    }

    private static void searchContacts(ContactManager manager) {
        System.out.print("Enter name, phone, or email to search: ");
        String keyword = scanner.nextLine().trim();

        List<Contact> results = manager.search(keyword);
        if (results.isEmpty()) {
            System.out.println("No matching contacts found.");
            return;
        }

        System.out.println("Found " + results.size() + " match(es):");
        System.out.println("-------------------------------------");
        for (Contact c : results) {
            System.out.println(c);
            System.out.println("-------------------------------------");
        }
    }

    private static void updateContact(ContactManager manager) {
        System.out.print("Enter the exact name of the contact to update: ");
        String name = scanner.nextLine().trim();

        if (manager.findByName(name).isEmpty()) {
            System.out.println("No contact found with that name.");
            return;
        }

        System.out.println("Leave a field blank to keep its current value.");
        System.out.print("New phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("New email: ");
        String email = scanner.nextLine().trim();
        System.out.print("New address: ");
        String address = scanner.nextLine().trim();

        boolean updated = manager.updateContact(name, phone, email, address);
        System.out.println(updated ? "Contact updated successfully." : "Update failed.");
    }

    private static void deleteContact(ContactManager manager) {
        System.out.print("Enter the exact name of the contact to delete: ");
        String name = scanner.nextLine().trim();

        System.out.print("Are you sure you want to delete \"" + name + "\"? (y/n): ");
        String confirm = scanner.nextLine().trim();

        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        boolean deleted = manager.deleteContact(name);
        System.out.println(deleted ? "Contact deleted." : "No contact found with that name.");
    }
}
