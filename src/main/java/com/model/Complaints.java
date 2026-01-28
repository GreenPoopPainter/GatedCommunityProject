package com.model;

import java.time.LocalDateTime;

public class Complaints {
	
	private long complaint_id;
	   private String user_id;
	    private String complaint_text;
	    private LocalDateTime complaint_date;
	    private String status;
	    private String resolution;
	    private LocalDateTime resolved_date;
	    private LocalDateTime last_updated;
	    
	    
		public Complaints() {
			
		}
		
		

		public Complaints(long complaint_id) {
			super();
			this.complaint_id = complaint_id;
		}



		public Complaints(long complaint_id, String user_id) {
			super();
			this.complaint_id = complaint_id;
			this.user_id = user_id;
		}



		public Complaints(long complaint_id, String user_id, String complaint_text, String status) {
			super();
			this.complaint_id = complaint_id;
			this.user_id = user_id;
			this.complaint_text = complaint_text;
			this.status = status;
		}
		
		



		public Complaints(long complaint_id, String user_id, String complaint_text) {
			super();
			this.complaint_id = complaint_id;
			this.user_id = user_id;
			this.complaint_text = complaint_text;
		}



		public Complaints(String user_id, String complaint_text) {
			super();
			this.user_id = user_id;
			this.complaint_text = complaint_text;
		}



		public Complaints(String user_id, String complaint_text, LocalDateTime complaint_date, String status,
				String resolution, LocalDateTime resolved_date, LocalDateTime last_updated) {
			super();
			this.user_id = user_id;
			this.complaint_text = complaint_text;
			this.complaint_date = complaint_date;
			this.status = status;
			this.resolution = resolution;
			this.resolved_date = resolved_date;
			this.last_updated = last_updated;
		}
		
		

		public Complaints(long complaint_id, String user_id, String complaint_text, LocalDateTime complaint_date,
				String status, String resolution, LocalDateTime resolved_date, LocalDateTime last_updated) {
			super();
			this.complaint_id = complaint_id;
			this.user_id = user_id;
			this.complaint_text = complaint_text;
			this.complaint_date = complaint_date;
			this.status = status;
			this.resolution = resolution;
			this.resolved_date = resolved_date;
			this.last_updated = last_updated;
		}

		public long getComplaint_id() {
			return complaint_id;
		}

		public void setComplaint_id(long complaint_id) {
			this.complaint_id = complaint_id;
		}

		public String getUser_id() {
			return user_id;
		}

		public void setUser_id(String user_id) {
			this.user_id = user_id;
		}

		public String getComplaint_text() {
			return complaint_text;
		}

		public void setComplaint_text(String complaint_text) {
			this.complaint_text = complaint_text;
		}

		public LocalDateTime getComplaint_date() {
			return complaint_date;
		}

		public void setComplaint_date(LocalDateTime complaint_date) {
			this.complaint_date = complaint_date;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getResolution() {
			return resolution;
		}

		public void setResolution(String resolution) {
			this.resolution = resolution;
		}

		public LocalDateTime getResolved_date() {
			return resolved_date;
		}

		public void setResolved_date(LocalDateTime resolved_date) {
			this.resolved_date = resolved_date;
		}

		public LocalDateTime getLast_updated() {
			return last_updated;
		}

		public void setLast_updated(LocalDateTime last_updated) {
			this.last_updated = last_updated;
		}

		@Override
		public String toString() {
			return "AppUsers [complaint_id=" + complaint_id + ", user_id=" + user_id + ", complaint_text="
					+ complaint_text + ", complaint_date=" + complaint_date + ", status=" + status + ", resolution="
					+ resolution + ", resolved_date=" + resolved_date + ", last_updated=" + last_updated + "]";

}
}
