package com.example.homeroom.controller;

import com.example.homeroom.dto.DtoHome;

public interface IHomeController {

	DtoHome findHomeById(Long id);
}
