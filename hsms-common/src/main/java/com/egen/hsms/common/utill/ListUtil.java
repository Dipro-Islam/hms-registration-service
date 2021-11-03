package com.egen.hsms.common.utill;

import java.util.List;

public class ListUtil {
	
	public static <T> Boolean isInList(List<T> l, T v){
		return l.stream().anyMatch(p -> v.equals(p));
	}
	
	public static <T> T firstInList(List<T> l, T v){
		return l.stream()
			.filter(p -> v.equals(p))
			.findFirst()
			.orElse(null);
	}
	
}
