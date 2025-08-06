package com.nt.service;

import java.util.List;

import com.nt.entity.Sheep;

public interface ISheepService 
{
	//Save sheep
	Sheep saveSheep(Sheep sheep);
	
	//get All the List of Sheep
	List<Sheep> getAllSheep();

	//find by id
	Sheep getSheepById(Integer sId);
	
	//delete Student By Id
	String deleteSheep(Integer sId);
}
