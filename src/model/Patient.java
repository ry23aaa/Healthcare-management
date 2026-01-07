package model;

public class Patient {

    private String id;
    private String name;
    private String age;
    private String gender;
    private String contact;

    public Patient(String id, String name, String age, String gender, String contact) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }
}
