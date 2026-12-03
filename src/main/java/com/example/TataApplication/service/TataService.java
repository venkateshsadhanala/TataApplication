package com.example.TataApplication.service;

import java.util.List;

import com.example.TataApplication.dao.TataEntity;

public interface TataService {

	public TataEntity createData(TataEntity entity);

	public TataEntity getData(int id);

	public List<TataEntity> getAllData();

	public TataEntity updateData(TataEntity entity, int  id);

	public void DeleteData(int id);
}
