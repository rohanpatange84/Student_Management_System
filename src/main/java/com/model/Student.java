package com.model;

import java.io.Serializable;
import java.security.Timestamp;
import java.sql.Date;
import java.util.Arrays;

public class Student implements Serializable {
	
		private int studentId;
	    private String studentName;
	    private Date dob;
	    private String gender;
	    private String mobileNumber;
	    private String email;
	    private String address;
	    private String branch;
	    private byte[] passportPhoto;
	    private Timestamp registrationDate;

	    // Default Constructor
	    public Student() {
	    }

	    // Parameterized Constructor
	    public Student(int studentId, String studentName, Date dob,
	                   String gender, String mobileNumber,
	                   String email, String address, String branch,
	                   byte[] passportPhoto, Timestamp registrationDate) {

	        this.studentId = studentId;
	        this.studentName = studentName;
	        this.dob = dob;
	        this.gender = gender;
	        this.mobileNumber = mobileNumber;
	        this.email = email;
	        this.address = address;
	        this.branch = branch;
	        this.passportPhoto = passportPhoto;
	        this.registrationDate = registrationDate;
	    }

	    // Getters and Setters

	    public int getStudentId() {
	        return studentId;
	    }

	    public void setStudentId(int studentId) {
	        this.studentId = studentId;
	    }

	    public String getStudentName() {
	        return studentName;
	    }

	    public void setStudentName(String studentName) {
	        this.studentName = studentName;
	    }

	    public Date getDob() {
	        return dob;
	    }

	    public void setDob(Date dob) {
	        this.dob = dob;
	    }

	    public String getGender() {
	        return gender;
	    }

	    public void setGender(String gender) {
	        this.gender = gender;
	    }

	    public String getMobileNumber() {
	        return mobileNumber;
	    }

	    public void setMobileNumber(String mobileNumber) {
	        this.mobileNumber = mobileNumber;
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

	    public String getBranch() {
	        return branch;
	    }

	    public void setBranch(String branch) {
	        this.branch = branch;
	    }

	    public byte[] getPassportPhoto() {
	        return passportPhoto;
	    }

	    public void setPassportPhoto(byte[] passportPhoto) {
	        this.passportPhoto = passportPhoto;
	    }

	    public Timestamp getRegistrationDate() {
	        return registrationDate;
	    }

	    public void setRegistrationDate(Timestamp registrationDate) {
	        this.registrationDate = registrationDate;
	    }

		@Override
		public String toString() {
			return "Student [studentId=" + studentId + ", studentName=" + studentName + ", dob=" + dob + ", gender="
					+ gender + ", mobileNumber=" + mobileNumber + ", email=" + email + ", address=" + address
					+ ", branch=" + branch + ", passportPhoto=" + Arrays.toString(passportPhoto) + ", registrationDate="
					+ registrationDate + "]";
		}
	    
	    

}
