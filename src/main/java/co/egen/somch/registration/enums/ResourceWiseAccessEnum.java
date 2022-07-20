package co.egen.somch.registration.enums;

import co.egen.somch.common.exception.InvalidEnumKeyException;
import co.egen.somch.common.exception.InvalidEnumValueException;

import java.util.Arrays;
import java.util.List;

/**
 * Instruction: if update this please update the value in Frontend enum as well
 * what accesses an employee will have on which resources
 * */
public enum ResourceWiseAccessEnum {
	
	CAN_PRESCRIBE_IN_ROOM("CAN_PRESCRIBE_IN_ROOM"),
	DO_RADIOLOGY_TEST_IN_ROOM("DO_RADIOLOGY_TEST_IN_ROOM");
	
	private final String value;
	
	ResourceWiseAccessEnum(String value) {
		this.value = value;
	}
	
	public String getValue() {
		return value;
	}
		
	public static ResourceWiseAccessEnum getEnumByKey(String key) {
		for (ResourceWiseAccessEnum item : ResourceWiseAccessEnum.values()) {
			if (item.toString().equals(key)) {
				return item;
			}
		}
		throw new InvalidEnumKeyException();
	}
	
	public static ResourceWiseAccessEnum getEnumByValue(String value) {
		for (ResourceWiseAccessEnum item : ResourceWiseAccessEnum.values()) {
			if (item.getValue().equals(value)) {
				return item;
			}
		}
		throw new InvalidEnumValueException();
	}
	
	public static List<ResourceWiseAccessEnum> getAllEnumList() {
		return Arrays.asList(ResourceWiseAccessEnum.values());
	}
	
	
	public static boolean isValidKey(String key) {
		for (ResourceWiseAccessEnum item : ResourceWiseAccessEnum.values()) {
			if (item.toString().equals(key)) {
				return true;
			}
		}
		throw new InvalidEnumKeyException();
	}
	
	public static boolean isValidValue(String value) {
		for (ResourceWiseAccessEnum item : ResourceWiseAccessEnum.values()) {
			if (item.getValue().equals(value)) {
				return true;
			}
		}
		throw new InvalidEnumValueException();
	}

}
