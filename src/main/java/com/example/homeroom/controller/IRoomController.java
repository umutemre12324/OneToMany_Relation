package com.example.homeroom.controller;

import com.example.homeroom.dto.DtoRoom;

public interface IRoomController {

	DtoRoom findRoomById(Long id);
}
