package com.example.homeroom.service;

import com.example.homeroom.dto.DtoHome;

public interface IHomeService {

	DtoHome findHomeById(Long id);
}
