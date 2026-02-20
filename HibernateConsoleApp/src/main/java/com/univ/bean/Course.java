package com.univ.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "COURSE_TBL")
public class Course {

    @Id
    @Column(name = "COURSE_ID")
    private String courseID;

    @Column(name = "COURSE_TITLE")
    private String courseTitle;

    @Column(name = "CREDITS")
    private int credits;

    @Column(name = "CAPACITY")
    private int capacity;

    @Column(name = "ENROLLED_COUNT")
    private int enrolledCount;

	public void setEnrolledCount(int count) {
		// TODO Auto-generated method stub
		
	}

	public int getEnrolledCount() {
		// TODO Auto-generated method stub
		return 0;
	}

	public int getCapacity() {
		// TODO Auto-generated method stub
		return 0;
	}

    // Getters and Setters
}