package com.example.homeroom.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoHome {

	private Long id;

	private String name;

	private List<DtoRoom> rooms;
}
