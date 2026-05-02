package com.klef.fsad.exam.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_table")
public class Order 
{
	@Id
	private long id;
	@Column(name = "ordername", length = 50,nullable= false)
	private String name;
	@Column(name = "orderdate",length = 50,nullable= false)
	private String date;
	@Column(name = "orderstatus")
	private boolean status;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) 
	{
		this.status = status;
	}
	@Override
	public String toString() 
	{
		return "Order [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	}
	
}
