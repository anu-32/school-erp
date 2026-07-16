package com.erp.school_erp.entity;

	import jakarta.persistence.*;

	@Entity
	@Table(name = "school")
	public class School {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long schoolId;

	    private String schoolName;
	    private String address;
	    private String status;

	    public Long getSchoolId() {
	        return schoolId;
	    }

	    public void setSchoolId(Long schoolId) {
	        this.schoolId = schoolId;
	    }

	    public String getSchoolName() {
	        return schoolName;
	    }

	    public void setSchoolName(String schoolName) {
	        this.schoolName = schoolName;
	    }

	    public String getAddress() {
	        return address;
	    }

	    public void setAddress(String address) {
	        this.address = address;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
	}

