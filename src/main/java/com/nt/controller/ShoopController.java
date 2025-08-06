package com.nt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Sheep;
import com.nt.service.ISheepService;

import jakarta.persistence.criteria.CriteriaBuilder.In;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/Sheep")
@RequiredArgsConstructor
public class ShoopController 
{
	
	public  final ISheepService service;
	
	//save sheep
	@PostMapping("/saveSheep")
	public ResponseEntity<?> saveSheep(@RequestBody Sheep sheep)
	{
		return new ResponseEntity<>(service.saveSheep(sheep),HttpStatus.CREATED);
	}
	//get All sheep 
	@GetMapping("/")
	public ResponseEntity<?> getAllSheep()
	{
		return new ResponseEntity<>(service.getAllSheep(),HttpStatus.OK);

	}
	
	//Get By Id
	@GetMapping("/{sId}")
	public ResponseEntity<?> findById(@PathVariable Integer sId)
	{
		return new ResponseEntity<> (service.getSheepById(sId),HttpStatus.OK);
	}
	
	//Delete By Id
	@DeleteMapping("/delete-api/{sId}")
	public ResponseEntity<?> deleteSheep(@PathVariable Integer sId)
	{
		return new  ResponseEntity<>(service.getSheepById(sId),HttpStatus.OK);
	}
	
	//PutMAppring
	@PutMapping("/editStudent")
	public ResponseEntity<?> editSheep(@RequestBody Sheep sheep)
	{
		return new ResponseEntity<> (service.saveSheep(sheep),HttpStatus.OK);
	}
}
