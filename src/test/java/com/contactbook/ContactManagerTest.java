package com.contactbook;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContactManagerTest {

    @TempDir
    Path tempDir;

    private ContactManager manager;

    @BeforeEach
    void setUp() {
        Path dataFile = tempDir.resolve("test-contacts.csv");
        manager = new ContactManager(new ContactRepository(dataFile.toString()));
    }

    @Test
    void addContact_addsSuccessfully() {
        boolean added = manager.addContact(new Contact("Alice", "111", "alice@example.com", "Wonderland"));
        assertTrue(added);
        assertEquals(1, manager.count());
    }

    @Test
    void addContact_rejectsDuplicate() {
        manager.addContact(new Contact("Alice", "111", "alice@example.com", "Wonderland"));
        boolean addedAgain = manager.addContact(new Contact("Alice", "111", "other@example.com", "Somewhere"));
        assertFalse(addedAgain);
        assertEquals(1, manager.count());
    }

    @Test
    void search_matchesNamePhoneOrEmailCaseInsensitively() {
        manager.addContact(new Contact("Bob Smith", "222-333", "bob@example.com", "Main St"));

        assertEquals(1, manager.search("bob").size());
        assertEquals(1, manager.search("222").size());
        assertEquals(1, manager.search("EXAMPLE.COM").size());
        assertEquals(0, manager.search("nonexistent").size());
    }

    @Test
    void updateContact_changesOnlyProvidedFields() {
        manager.addContact(new Contact("Carol", "444", "carol@example.com", "Old Address"));

        boolean updated = manager.updateContact("Carol", "", "", "New Address");

        assertTrue(updated);
        Contact carol = manager.findByName("Carol").orElseThrow();
        assertEquals("444", carol.getPhone());
        assertEquals("carol@example.com", carol.getEmail());
        assertEquals("New Address", carol.getAddress());
    }

    @Test
    void updateContact_returnsFalseWhenNotFound() {
        assertFalse(manager.updateContact("Nobody", "1", "a@b.com", "X"));
    }

    @Test
    void deleteContact_removesExistingContact() {
        manager.addContact(new Contact("Dave", "555", "dave@example.com", "Elm St"));
        boolean deleted = manager.deleteContact("Dave");

        assertTrue(deleted);
        assertEquals(0, manager.count());
    }

    @Test
    void deleteContact_returnsFalseWhenNotFound() {
        assertFalse(manager.deleteContact("Ghost"));
    }

    @Test
    void getAllContacts_returnsSortedByName() {
        manager.addContact(new Contact("Zoe", "1", "zoe@example.com", "Z St"));
        manager.addContact(new Contact("Amy", "2", "amy@example.com", "A St"));
        manager.addContact(new Contact("Mia", "3", "mia@example.com", "M St"));

        List<Contact> all = manager.getAllContacts();

        assertEquals("Amy", all.get(0).getName());
        assertEquals("Mia", all.get(1).getName());
        assertEquals("Zoe", all.get(2).getName());
    }

    @Test
    void persistsAcrossManagerInstances() {
        Path dataFile = tempDir.resolve("persist-test.csv");
        ContactRepository repo = new ContactRepository(dataFile.toString());

        ContactManager first = new ContactManager(repo);
        first.addContact(new Contact("Eve", "666", "eve@example.com", "Garden"));

        ContactManager second = new ContactManager(new ContactRepository(dataFile.toString()));
        assertEquals(1, second.count());
        assertTrue(second.findByName("Eve").isPresent());
    }
}
