package model;

import java.io.Serializable;

public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String name;
    protected String dob;
    protected String gender;
    protected String contact;
    protected String email;

    public Person(String name, String dob, String gender, String contact, String email) {
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.contact = contact;
        this.email = email;
    }

    public String getPersonDetails() {
        return "Name: " + name + ", DOB: " + dob + ", Gender: " + gender +
               ", Contact: " + contact + ", Email: " + email;
    }

    public void updateContactInfo(String contact, String email) {
        this.contact = contact;
        this.email = email;
    }
}
