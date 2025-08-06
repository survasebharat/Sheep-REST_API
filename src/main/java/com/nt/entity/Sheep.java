package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Sheep_Det")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sheep 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="sId")
	private Integer sId;
	@Column(name="sName")
	private String sName;
	@Column(name="swait")
	private String sWait;
	@Column(name="sAge")
	private Integer sAge;
	@Column(name="sDesigs")
	private String sDesigs;
	
	
	
	
	
	

}
