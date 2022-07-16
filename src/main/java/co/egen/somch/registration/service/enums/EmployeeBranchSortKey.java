package co.egen.somch.registration.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum EmployeeBranchSortKey {
  EMPLOYEE_ID("employeeId", "employeeId"),
  BRANCH_ID("branchId", "branchId");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  EmployeeBranchSortKey(String paramSortKey, String querySortKey) {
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
    EmployeeBranchSortKey[] sortKeys = EmployeeBranchSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
