package co.egen.somch.registration.enums;

import co.egen.somch.common.exception.InvalidEnumKeyException;
import co.egen.somch.common.exception.InvalidEnumValueException;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum LookupEnum {
	//todo: if update this please update the value in Frontend enum as well

	GENDER("gender"),
	BLOOD_GROUP("blood group"),
	MARITAL("marital status"),
	REG_TYPE("registration type"),
	PATIENT_TYPE("patient type"),
	//EMPLOYEE_TYPE("employee type"),
	HR_TYPE("HR type"),
	NATIONALITY("nationality"),
	RELIGION("religion"),
	OCCUPATION("occupation"),
	RELATIONSHIP("relationship"),
	DIVISION("division"),
	DISTRICT("district"),
	UPAZILA("upazila"),
	THANA("thana"),
	FLOOR("floor"),
	BUILDING("Building"),
	SALUTATION("salutation"),
	JOB_TYPE("job type"),
	JOB_TITLE("job title"),
  PATIENT_OCCUPATION("patient occupation"),
	
	CHIEF_COMPLAINT("chief complaint"),
	ADVICE("advice");
	
	private final String value;
	
	LookupEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
	
	public static LookupEnum getEnumByKey(String key) {
		for (LookupEnum item : LookupEnum.values()) {
			if (item.toString().equals(key)) {
				return item;
			}
		}
		throw new InvalidEnumKeyException();
	}
	
	public static LookupEnum getEnumByValue(String value) {
		for (LookupEnum item : LookupEnum.values()) {
			if (item.getValue().equals(value)) {
				return item;
			}
		}
		throw new InvalidEnumValueException();
	}
	
	public static List<LookupEnum> getAllEnumList() {
		return Arrays.asList(LookupEnum.values());
	}
	
	public static List<String> getAllEnumListInString() {
		List<String> list = new ArrayList<String>();
		for (LookupEnum item : LookupEnum.values()) {
			list.add(item.toString());
		}
		return list;
	}
	
	public static boolean isValidKey(String key) {
		for (LookupEnum item : LookupEnum.values()) {
			if (item.toString().equals(key)) {
				return true;
			}
		}
		throw new InvalidEnumKeyException();
	}
	
	public static boolean isValidValue(String value) {
		for (LookupEnum item : LookupEnum.values()) {
			if (item.getValue().equals(value)) {
				return true;
			}
		}
		throw new InvalidEnumValueException();
	}
	
	public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
		List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
		for (LookupEnum item : LookupEnum.values()) {
			list.add(new Pair<>(item.toString(),item.getValue()));
		}
		return list;
	}
	
}
