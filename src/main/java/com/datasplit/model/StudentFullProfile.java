package com.datasplit.model;

public class StudentFullProfile {
    private String studentId;
    private String name;
    private String studentClass;
    private int age;
    private String dob;
    private String fatherName;
    private String motherName;
    private String motherTongue;
    private String nativePlace;
    private double income;
    private String email;
    private String phoneNumber;
    private String aadharNumber;

    public StudentFullProfile() {}

    // Identification Getters/Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }

    // Personal Details Getters/Setters
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }
    public String getMotherName() { return motherName; }
    public void setMotherName(String motherName) { this.motherName = motherName; }
    public String getMotherTongue() { return motherTongue; }
    public void setMotherTongue(String motherTongue) { this.motherTongue = motherTongue; }
    public String getNativePlace() { return nativePlace; }
    public void setNativePlace(String nativePlace) { this.nativePlace = nativePlace; }
    public double getIncome() { return income; }
    public void setIncome(double income) { this.income = income; }

    // Contact & Security Getters/Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }
}