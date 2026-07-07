package com.example.homeroom.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.homeroom.controller.IHomeController;
import com.example.homeroom.dto.DtoHome;
import com.example.homeroom.service.IHomeService;

@RestController
@RequestMapping("/rest/api/home")
public class HomeController implements IHomeController {

	@Autowired
	private IHomeService homeService;

	@Override
	@GetMapping(path = "/get-home/{id}")
	public DtoHome findHomeById(@PathVariable(name = "id") Long id) {
		return homeService.findHomeById(id);
	}
}
