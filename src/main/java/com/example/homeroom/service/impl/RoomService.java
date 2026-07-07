package com.example.homeroom.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.homeroom.dto.DtoRoom;
import com.example.homeroom.repository.RoomRepository;
import com.example.homeroom.service.IRoomService;

@Service
public class RoomService implements IRoomService {

	@Autowired
	private RoomRepository roomRepository;

	@Override
	public DtoRoom findRoomById(Long id) {
		roomRepository.findById(id);
		return new DtoRoom();
	}
}
