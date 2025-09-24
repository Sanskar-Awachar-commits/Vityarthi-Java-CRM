package edu.ccrm.domain;

// An abstract class defining common properties for a person
public abstract class Person {

    protected String id;
    protected String fullName;

    public Person(String id, String fullName) {
        // Assert that IDs are not null for data integrity
        assert id != null : "Person ID must not be null.";
        this.id = id;
        this.fullName = fullName;
    }

    // Abstract method to be implemented by subclasses (polymorphism)
    public abstract void printProfile();

    // Getters and Setters (Encapsulation)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id='" + id + '\'' +
                ", fullName='" + fullName + '\'' +
                '}';
    }
}