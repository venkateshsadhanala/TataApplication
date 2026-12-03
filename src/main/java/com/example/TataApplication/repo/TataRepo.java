package com.example.TataApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TataApplication.dao.TataEntity;

public interface TataRepo extends JpaRepository<TataEntity, Integer> {

}
