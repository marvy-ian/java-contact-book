package com.contactbook;

import java.util.Objects;

/**
 * Represents a single contact entry in the address book.
 */
public class Contact {

    private String name;
    private String phone;
    private String email;
    private String address;

    public Contact(String name, String phone, String email, String address) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Serializes the contact into a single CSV line.
     * Commas inside fields are escaped so they don't break parsing.
     */
    public String toCsvLine() {
        return String.join(",",
                escape(name),
                escape(phone),
                escape(email),
                escape(address));
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace(",", ";");
    }

    /**
     * Parses a CSV line (as produced by {@link #toCsvLine()}) back into a Contact.
     */
    public static Contact fromCsvLine(String line) {
        String[] parts = line.split(",", -1);
        String name = parts.length > 0 ? parts[0] : "";
        String phone = parts.length > 1 ? parts[1] : "";
        String email = parts.length > 2 ? parts[2] : "";
        String address = parts.length > 3 ? parts[3] : "";
        return new Contact(name, phone, email, address);
    }

    @Override
    public String toString() {
        return String.format(
                "Name    : %s%n" +
                "Phone   : %s%n" +
                "Email   : %s%n" +
                "Address : %s",
                name, phone, email, address);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contact)) return false;
        Contact contact = (Contact) o;
        return name.equalsIgnoreCase(contact.name)
                && phone.equals(contact.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), phone);
    }
}
