/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author longb
 */
public class StudentList {

    public String rollNumber;
    public String firstName;
    public String lastName;
    public String birthday;
    public String gender;
    public Specializations specialization;
    public String english1;
    public String english2;
    public String english3;
    public String english4;

    public StudentList() {
    }

    public StudentList(String rollNumber, String firstName, String lastName, String birthday, String gender, Specializations specialization, String english1, String english2, String english3, String english4) {
        this.rollNumber = rollNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthday = birthday;
        this.gender = gender;
        this.specialization = specialization;
        this.english1 = english1;
        this.english2 = english2;
        this.english3 = english3;
        this.english4 = english4;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Specializations getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specializations specialization) {
        this.specialization = specialization;
    }

    public String getEnglish1() {
        return english1;
    }

    public void setEnglish1(String english1) {
        this.english1 = english1;
    }

    public String getEnglish2() {
        return english2;
    }

    public void setEnglish2(String english2) {
        this.english2 = english2;
    }

    public String getEnglish3() {
        return english3;
    }

    public void setEnglish3(String english3) {
        this.english3 = english3;
    }

    public String getEnglish4() {
        return english4;
    }

    public void setEnglish4(String english4) {
        this.english4 = english4;
    }

    

}
