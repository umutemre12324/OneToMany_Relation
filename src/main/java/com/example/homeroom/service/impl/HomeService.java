package com.example.homeroom.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.homeroom.dto.DtoHome;
import com.example.homeroom.repository.HomeRepository;
import com.example.homeroom.service.IHomeService;

@Service
public class HomeService implements IHomeService {

	@Autowired
	private HomeRepository homeRepository;

	@Override
	public DtoHome findHomeById(Long id) {
		homeRepository.findById(id);
		return new DtoHome();
	}
}
