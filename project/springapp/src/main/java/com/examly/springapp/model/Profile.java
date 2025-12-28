// package com.examly.springapp.model;

// import java.time.LocalDate;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity
// public class Profile {

//     @Id
//     @GeneratedValue(strategy =  GenerationType.IDENTITY)
//     private int profileId;

//     private String firstName;
//     private String lastName;
//     private String address;
//     private LocalDate dob;
//     private String gender;

//     @ManyToOne
//     @JoinColumn(name = "user_id")
//     private User user;

//     public int getProfileId() {
//         return profileId;
//     }

//     public void setProfileId(int profileId) {
//         this.profileId = profileId;
//     }

//     public String getFirstName() {
//         return firstName;
//     }

//     public void setFirstName(String firstName) {
//         this.firstName = firstName;
//     }

//     public String getLastName() {
//         return lastName;
//     }

//     public void setLastName(String lastName) {
//         this.lastName = lastName;
//     }

//     public String getAddress() {
//         return address;
//     }

//     public void setAddress(String address) {
//         this.address = address;
//     }

//     public LocalDate getDob() {
//         return dob;
//     }

//     public void setDob(LocalDate dob) {
//         this.dob = dob;
//     }

//     public String getGender() {
//         return gender;
//     }

//     public void setGender(String gender) {
//         this.gender = gender;
//     }

//     public User getUser() {
//         return user;
//     }

//     public void setUser(User user) {
//         this.user = user;
//     }

//     public Profile() {
//     }

//     public Profile(String firstName, String lastName, String address, LocalDate dob, String gender, User user) {
//         this.firstName = firstName;
//         this.lastName = lastName;
//         this.address = address;
//         this.dob = dob;
//         this.gender = gender;
//         this.user = user;
//     }

     
// }
package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String address;
    private String dob;
    private String gender;

    @ManyToOne
    private UserAccount user;

    public Profile(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getFirstName(){return firstName;}
    public void setFirstName(String firstName){this.firstName=firstName;}

    public String getLastName(){return lastName;}
    public void setLastName(String lastName){this.lastName=lastName;}

    public String getAddress(){return address;}
    public void setAddress(String address){this.address=address;}

    public String getDob(){return dob;}
    public void setDob(String dob){this.dob=dob;}

    public String getGender(){return gender;}
    public void setGender(String gender){this.gender=gender;}

    public UserAccount getUser(){return user;}
    public void setUser(UserAccount user){this.user=user;}
}

