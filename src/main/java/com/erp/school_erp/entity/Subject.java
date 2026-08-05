package com.erp.school_erp.entity;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import com.erp.school_erp.entity.ClassRoom;


@Entity
@Table(name="subjects")
public class Subject {
	
	@ManyToOne
	@JoinColumn(name = "teacher_id",nullable = false)
	private Teacher teacher;
	
	@ManyToOne
	@JoinColumn(name = "class_id",nullable = false)
	private ClassRoom classRoom;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long subjectId;
	private String subjectName;
	private String subjectCode;
	private String description;
	private String status;
	public Long getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(Long subjectId) {
		this.subjectId = subjectId;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	public String getSubjectCode() {
		return subjectCode;
	}
	public void setSubjectCode(String subjectCode) {
		this.subjectCode = subjectCode;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public Teacher getTeacher() {
	    return teacher;
	}

	public void setTeacher(Teacher teacher) {
	    this.teacher = teacher;
	}
	public ClassRoom getClassRoom() {
	    return classRoom;
	}

	public void setClassRoom(ClassRoom classRoom) {
	    this.classRoom = classRoom;
	}
	
}
