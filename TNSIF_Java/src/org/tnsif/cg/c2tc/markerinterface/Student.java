package org.tnsif.cg.c2tc.markerinterface;

public class Student implements Registration {

	
	    private int id;
	    /**
		 * @return the id
		 */
		public int getId() {
			return id;
		}

		/**
		 * @param id the id to set
		 */
		public void setId(int id) {
			this.id = id;
		}

		/**
		 * @return the name
		 */
		public String getName() {
			return name;
		}

		/**
		 * @param name the name to set
		 */
		public void setName(String name) {
			this.name = name;
		}

		/**
		 * @return the fees
		 */
		public double getFees() {
			return fees;
		}

		/**
		 * @param fees the fees to set
		 */
		public void setFees(double fees) {
			this.fees = fees;
		}

		/**
		 * @return the course
		 */
		public String getCourse() {
			return course;
		}

		/**
		 * @param course the course to set
		 */
		public void setCourse(String course) {
			this.course = course;
		}

		private String name;
	    private double fees;
	    private String course;
	    
	    public Student(int id,String name,double fees,String course)
	    {
	    	this.id=id;
	    	this.name=name;
	    	this.fees=fees;
	    	this.course=course;
	    }
	}
