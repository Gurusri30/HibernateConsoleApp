package com.univ.bean;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "ENROLLMENT_TBL")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "enroll_seq")
    @SequenceGenerator(name = "enroll_seq",
            sequenceName = "ENROLL_SEQ",
            allocationSize = 1)
    @Column(name = "ENROLLMENT_ID")
    private int enrollmentID;

    @Column(name = "COURSE_ID")
    private String courseID;

    @Column(name = "STUDENT_ID")
    private String studentID;

    @Column(name = "STUDENT_NAME")
    private String studentName;

    @Temporal(TemporalType.DATE)
    @Column(name = "ENROLLMENT_DATE")
    private Date enrollmentDate;

    @Column(name = "STATUS")
    private String status;

	public void setStatus(String string) {
		// TODO Auto-generated method stub
		
	}

	public void setStudentName(String studentName2) {
		// TODO Auto-generated method stub
		
	}

	public void setStudentID(String studentID2) {
		// TODO Auto-generated method stub
		
	}

	public void setCourseID(String courseID2) {
		// TODO Auto-generated method stub
		
	}

	public void setEnrollmentDate(Date date) {
		// TODO Auto-generated method stub
		
	}

    // Getters and Setters
}