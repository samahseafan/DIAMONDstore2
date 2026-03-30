package com.example.diamondstore;

public class User {
    private String firstName;
    private String lastName;
    private String email;       // Username / Email
    private String phone;
    private String address;
    private String photoURL;    // رابط الصورة الشخصية (اختياري)

    // Constructor لازم يكون موجود بدون أي تعديل عند Firebase
    public User() {}

    public User(String firstName, String lastName, String email,
                String phone, String address, String photoURL) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.photoURL = photoURL;
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getPhotoURL() { return photoURL; }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setPhotoURL(String photoURL) { this.photoURL = photoURL; }
}
