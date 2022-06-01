package co.egen.somch.registration.enums;

import co.egen.somch.common.exception.InvalidEnumKeyException;
import co.egen.somch.common.exception.InvalidEnumValueException;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum LookupEnum {
    //todo: if update this please update the value in Frontend enum as well

    GENDER("gender", null),
    BLOOD_GROUP("blood group", null),
    MARITAL("marital status", null),
    REG_TYPE("registration type", null),
    PATIENT_TYPE("patient type", null),
    //EMPLOYEE_TYPE("employee type", null),
    HR_TYPE("HR type", null),
    NATIONALITY("nationality", null),
    RELIGION("religion", null),
    OCCUPATION("occupation", null),
    RELATIONSHIP("relationship", null),
    COUNTRY("country", null),
    DIVISION("division", "COUNTRY"),
    DISTRICT("district", "DIVISION"),
    UPAZILA("upazila", "DISTRICT"),
    THANA("thana", "DISTRICT"),
    BUILDING("Building", null),
    FLOOR("floor", "BUILDING"),
    SALUTATION("salutation", null),
    JOB_TYPE("job type", null),
    JOB_TITLE("job title", null),
    PATIENT_OCCUPATION("patient occupation", null),
    APPOINTMENT_DISPLAY("appointment display", null),

    CHIEF_COMPLAINT("chief complaint", null),
    ADVICE("advice", null);

    private final String value;
    private final String parentKey;

    LookupEnum(String value, String parentKey) {
        this.value = value;
        this.parentKey = parentKey;
    }

    public String getValue() {
        return value;
    }

    public String getParentKey() {
        return parentKey;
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

    public static LookupEnum getEnumByParentKey(String parentKey) {
        for (LookupEnum item : LookupEnum.values()) {
            if (item.getParentKey().equals(parentKey)) {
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
            list.add(new Pair<>(item.toString(), item.getValue()));
        }
        return list;
    }

    public static List<Triplet<String, String, String>> getEnumListWithKeyAndValueAndParentKey() {
        List<Triplet<String, String, String>> list = new ArrayList<>();
        for (LookupEnum item : LookupEnum.values()) {
            list.add(new Triplet<>(item.toString(), item.getValue(), item.getParentKey()));
        }
        return list;
    }
}
