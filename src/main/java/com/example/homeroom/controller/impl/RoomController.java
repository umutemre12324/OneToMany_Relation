package com.example.homeroom.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.homeroom.controller.IRoomController;
import com.example.homeroom.dto.DtoRoom;
import com.example.homeroom.service.IRoomService;

@RestController
@RequestMapping("/rest/api/room")
public class RoomController implements IRoomController {

	@Autowired
	private IRoomService roomService;

	@Override
	@GetMapping(path = "/get-room/{id}")
	public DtoRoom findRoomById(@PathVariable(name = "id") Long id) {
		return roomService.findRoomById(id);
	}
}
