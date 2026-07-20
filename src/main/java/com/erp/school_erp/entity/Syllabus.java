package com.erp.school_erp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="syllabus")
public class Syllabus {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long syllabusId;
	 private String title;
	 private String fileName;
	 private String status;
	  
	 @ManyToOne
	 @JoinColumn(name="class-Id")
	 private ClassRoom classRoom;
	 
	 public Long getSyllabusId() {
		 return syllabusId;
	 }
	 public void setSyllabusId(Long syllabusId) {
		 this.syllabusId = syllabusId;
	 }
	 public String getTitle() {
		 return title;
	 }
	 public void setTitle(String title) {
		 this.title = title;
	 }
	 public String getFileName() {
		 return fileName;
	 }
	 public void setFileName(String fileName) {
		 this.fileName = fileName;
	 }
	 public String getStatus() {
		 return status;
	 }
	 public void setStatus(String status) {
		 this.status = status;
	 }
	 public ClassRoom getClassRoom() {
		 return classRoom;
	 }
	 public void setClassRoom(ClassRoom classRoom) {
		 this.classRoom = classRoom;
	 }
	
	 
}
