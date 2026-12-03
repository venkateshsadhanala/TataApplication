package com.example.TataApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TataApplication.dao.TataEntity;
import com.example.TataApplication.service.TataServiceImpl;

@RestController
@RequestMapping("/tata")
public class TataController {

	@Autowired
	public TataServiceImpl impl;

	@PostMapping("/posting")
	public ResponseEntity<TataEntity> createData(@RequestBody TataEntity entity) {
		TataEntity data = impl.createData(entity);
		return new ResponseEntity<TataEntity>(data, HttpStatus.OK);
	}

	@GetMapping("getdata/{id}")
	public ResponseEntity<TataEntity> getData(@PathVariable int id) {
		TataEntity data = impl.getData(id);
		return new ResponseEntity<TataEntity>(data, HttpStatus.OK);
	}

	@GetMapping("/getall")
	public List<TataEntity> getAllData() {
		List<TataEntity> allData = impl.getAllData();
		return allData;
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<TataEntity> updateData(@RequestBody TataEntity entity, @PathVariable int id) {
		TataEntity updateData = impl.updateData(entity, id);
		return new ResponseEntity<TataEntity>(updateData, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public void DeleteData(@PathVariable int id) {
		impl.DeleteData(id);
	}
}
