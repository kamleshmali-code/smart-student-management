package example;

public class Student {

    private String name;
    private Address address;

    
    public Student() {
        System.out.println("Student Object Created");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Student Name: " + name);
        address.show();
    }
    
    public void setAddress(Address address) {
        this.address = address;
    }
}
