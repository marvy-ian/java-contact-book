package com.contactbook;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles reading and writing contacts to a CSV file on disk so that
 * data survives between program runs.
 */
public class ContactRepository {

    private final Path filePath;

    public ContactRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    /**
     * Loads all contacts from the backing file.
     * Returns an empty list if the file does not exist yet.
     */
    public List<Contact> load() {
        List<Contact> contacts = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return contacts;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    contacts.add(Contact.fromCsvLine(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: could not read contacts file (" + e.getMessage() + ")");
        }

        return contacts;
    }

    /**
     * Overwrites the backing file with the given list of contacts.
     */
    public void save(List<Contact> contacts) {
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {

            for (Contact contact : contacts) {
                writer.write(contact.toCsvLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: could not save contacts (" + e.getMessage() + ")");
        }
    }
}
