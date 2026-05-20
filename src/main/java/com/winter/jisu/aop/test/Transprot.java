package com.winter.jisu.aop.test;

import org.springframework.stereotype.Component;

@Component
public class Transprot {
	
	
	public int takeBus(int num) {
		System.out.println("===> [Core Logic] " + num + " 번 버스 이용 중...");
		return 2000;
	}
	
	
	public String takeSubway(String color) {
		System.out.println("===> [Core Logic] " + color + "노선 이용 중...");
		return color + "Subway";
	}

	
	public void useTaxi() {
		System.out.println("=== > [Core Logic] 택시 이용 중...");		
	}
	
	
	public void walk() {
		System.out.println("===> [Core Logic] 목적지까지 걷는 중..");
	}
}