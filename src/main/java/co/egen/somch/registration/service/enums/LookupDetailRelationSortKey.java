package co.egen.somch.registration.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum LookupDetailRelationSortKey {
  LOOKUP_ENUM_RELATION_ENUM_KEY("lookupEnumRelationEnumKey", "lookupEnumRelationEnumKey"),

  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  LookupDetailRelationSortKey(String paramSortKey, String querySortKey) {
    this.paramSortKey = paramSortKey;
    this.querySortKey = querySortKey;
  }

  public String getParamSortKey() {
    return this.paramSortKey;
  }

  public String getQuerySortKey() {
    return this.querySortKey;
  }

  static {
    LookupDetailRelationSortKey[] sortKeys = LookupDetailRelationSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
