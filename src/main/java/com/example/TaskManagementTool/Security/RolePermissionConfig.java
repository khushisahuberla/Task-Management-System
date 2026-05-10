package com.example.TaskManagementTool.Security;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.example.TaskManagementTool.Enum.Permission;
import com.example.TaskManagementTool.Enum.Role;

public class RolePermissionConfig {

	public static Map<Role, Set<Permission>>getRoleBasePermission(){
		
		Map<Role,Set<Permission>>map =  new HashMap<>();
		
		map.put(Role.ADMIN, new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,
				Permission.ISSUE_EDIT,
				Permission.ISSUE_CREATE,
				Permission.ISSUE_DELETE,
				Permission.ISSUE_ASSIGN,
				Permission.ISSUE_DELETE,
				Permission.WORKFLOW_TRANSACTION,
				Permission.USER_MANAGE
				)));
		map.put(Role.MANAGER, new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,
				Permission.ISSUE_EDIT,
				Permission.ISSUE_CREATE,
				Permission.ISSUE_DELETE,
				Permission.ISSUE_ASSIGN,
				Permission.COMMENT_ADD,
				Permission.WORKFLOW_TRANSACTION)));
		
	   map.put(Role.TESTER, new HashSet<>(Arrays.asList(Permission.ISSUE_VIEW,
			  Permission.COMMENT_ADD)));
	  
	  return map;
	}
}




























