package com.example.TataApplication.service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TataApplication.dao.TataEntity;
import com.example.TataApplication.repo.TataRepo;

@Service
public class TataServiceImpl implements TataService {

	@Autowired
	private TataRepo repo;

	@Override
	public TataEntity createData(TataEntity entity) {
		TataEntity save = repo.save(entity);
		return save;
	}

	@Override
	public TataEntity getData(int id) {
		Optional<TataEntity> byId = repo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		TataEntity tataEntity = byId.get();
		return tataEntity;
	}

	@Override
	public List<TataEntity> getAllData() {
		List<TataEntity> all = repo.findAll();
		return all;
	}

	@Override
	public TataEntity updateData(TataEntity entity, int id) {
		Optional<TataEntity> byId = repo.findById(id);

		if (byId.isPresent()) {
			TataEntity tataEntity = byId.get();

			if (entity.getName() != null && !(entity.getName().isEmpty())) {
				tataEntity.setName(entity.getName());
			}

			if (entity.getAddress() != null && !(entity.getAddress().isEmpty())) {
				tataEntity.setAddress(entity.getAddress());
			}

			if (entity.getEmail() != null && !(entity.getEmail().isEmpty())) {
				tataEntity.setEmail(entity.getEmail());
			}
			if (entity.getStreet() != null && !(entity.getStreet().isEmpty())) {
				tataEntity.setStreet(entity.getStreet());
			}

			if (entity.getVillage() != null && !(entity.getVillage().isEmpty())) {
				tataEntity.setVillage(entity.getVillage());
			}
			return repo.save(tataEntity);
		} else {
			throw new RuntimeException("Data not found");
		}
	}

	@Override
	public void DeleteData(int id) {
		repo.deleteById(id);
	}

}
