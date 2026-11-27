package com.finonyx.ams.jobs.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="SMS_JOB_STATUS")
public class Sms_job_status  implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@Column
	private String process;

	@Column
	private String status;

	public String getProcess() {
		return process;
	}

	public void setProcess(String process) {
		this.process = process;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
