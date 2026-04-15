package com.example.demo.adminModel;

import jakarta.persistence.*;

@Entity
@Table(name = "admin")
public class adminModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long adminID;

	@Column(name = "admin_name")
	private String adminName;

	@Column(name = "admin_password")
	private String adminPassword;

	public adminModel() {}

	public adminModel(String adminName, String adminPassword) {
		this.adminName = adminName;
		this.adminPassword = adminPassword;
	}

	public long getAdminID() {
		return adminID;
	}

	public void setAdminID(long adminID) {
		this.adminID = adminID;
	}

	public String getAdminName() {
		return adminName;
	}

	public void setAdminName(String adminName) {
		this.adminName = adminName;
	}

	public String getAdminPassword() {
		return adminPassword;
	}

	public void setAdminPassword(String adminPassword) {
		this.adminPassword = adminPassword;
	}
}