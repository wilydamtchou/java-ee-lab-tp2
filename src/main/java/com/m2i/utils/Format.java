package com.m2i.utils;

import java.util.ArrayList;
import java.util.List;

public class Format {
	public static String toUpper(String s) {
		if (s != null) {
			return s.toUpperCase();
		} else {
			return "";
		}
	}

	public static List<String> getData() {
		List<String> data = new ArrayList<>();
		data.add("Bob");
		data.add("Alice");

		return data;
	}

}
