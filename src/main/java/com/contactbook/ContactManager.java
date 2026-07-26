package com.contactbook;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * In-memory manager for contacts. Delegates persistence to a
 * {@link ContactRepository} so this class stays focused on business logic.
 */
public class ContactManager {

    private final List<Contact> contacts;
    private final ContactRepository repository;

    public ContactManager(ContactRepository repository) {
        this.repository = repository;
        this.contacts = new ArrayList<>(repository.load());
    }

    public boolean addContact(Contact contact) {
        if (contacts.contains(contact)) {
            return false; // duplicate name + phone
        }
        contacts.add(contact);
        persist();
        return true;
    }

    public List<Contact> getAllContacts() {
        List<Contact> sorted = new ArrayList<>(contacts);
        sorted.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    /**
     * Case-insensitive search that matches on name, phone, or email.
     */
    public List<Contact> search(String keyword) {
        String needle = keyword.toLowerCase();
        List<Contact> results = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(needle)
                    || c.getPhone().toLowerCase().contains(needle)
                    || c.getEmail().toLowerCase().contains(needle)) {
                results.add(c);
            }
        }
        return results;
    }

    public Optional<Contact> findByName(String name) {
        return contacts.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public boolean updateContact(String name, String newPhone, String newEmail, String newAddress) {
        Optional<Contact> found = findByName(name);
        if (found.isEmpty()) {
            return false;
        }
        Contact contact = found.get();
        if (newPhone != null && !newPhone.isBlank()) contact.setPhone(newPhone);
        if (newEmail != null && !newEmail.isBlank()) contact.setEmail(newEmail);
        if (newAddress != null && !newAddress.isBlank()) contact.setAddress(newAddress);
        persist();
        return true;
    }

    public boolean deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
        if (removed) {
            persist();
        }
        return removed;
    }

    public int count() {
        return contacts.size();
    }

    private void persist() {
        repository.save(contacts);
    }
}
