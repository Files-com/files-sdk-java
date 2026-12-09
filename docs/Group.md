# Files.Models.Group

## Example Group Object

```
{
  "id": 1,
  "name": "owners",
  "allowed_ips": "10.0.0.0/8\n127.0.0.1",
  "admin_ids": "1",
  "notes": "example",
  "user_ids": "1",
  "usernames": "user",
  "ai_assistant_personality_id": 1,
  "ftp_permission": true,
  "sftp_permission": true,
  "dav_permission": true,
  "restapi_permission": true,
  "s3_compatible_endpoint_permission": true,
  "desktop_configuration_profile_id": 1,
  "integration_centric_profile_id": 1,
  "preferred_workspace_id": 1,
  "site_id": 1,
  "workspace_id": 1
}
```

* `id` / `id`  (int64): Group ID
* `name` / `name`  (string): Group name
* `allowed_ips` / `allowedIps`  (string): A list of allowed IPs if applicable.  Newline delimited
* `admin_ids` / `adminIds`  (string): Comma-delimited list of Group Admin user IDs. These users are also group members and are included in `user_ids`.
* `notes` / `notes`  (string): Notes about this group
* `user_ids` / `userIds`  (string): Comma-delimited list of user IDs who belong to this group, including all Group Admins.
* `usernames` / `usernames`  (string): Comma-delimited list of usernames who belong to this group (separated by commas)
* `ai_assistant_personality_id` / `aiAssistantPersonalityId`  (int64): AI Assistant Personality ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user or Partner assignment overrides it.
* `ftp_permission` / `ftpPermission`  (boolean): If true, users in this group can use FTP to login.  This will override a false value of `ftp_permission` on the user level.
* `sftp_permission` / `sftpPermission`  (boolean): If true, users in this group can use SFTP to login.  This will override a false value of `sftp_permission` on the user level.
* `dav_permission` / `davPermission`  (boolean): If true, users in this group can use WebDAV to login.  This will override a false value of `dav_permission` on the user level.
* `restapi_permission` / `restapiPermission`  (boolean): If true, users in this group can use the REST API to login.  This will override a false value of `restapi_permission` on the user level.
* `s3_compatible_endpoint_permission` / `s3CompatibleEndpointPermission`  (boolean): If true, users in this group can access the S3-compatible endpoint. This will override a false value of `s3_compatible_endpoint_permission` on the user level. Defaults to false.
* `desktop_configuration_profile_id` / `desktopConfigurationProfileId`  (int64): Desktop Configuration Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `integration_centric_profile_id` / `integrationCentricProfileId`  (int64): Integration Centric Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `preferred_workspace_id` / `preferredWorkspaceId`  (int64): Custom Workspace a new Group member will use as their Preferred Workspace if they have no saved preference. The Group must have a Permission in that Workspace.
* `site_id` / `siteId`  (int64): Site ID
* `workspace_id` / `workspaceId`  (int64): Workspace ID


---

## List Groups

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("include_parent_site_groups", false);
parameters.put("include_default_workspace_groups", false);
ListIterator<Group> groups = Group.list(parameters, null);
```

### Parameters

* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `site_id`, `workspace_id` or `name`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `name` and `workspace_id`. Valid field combinations are `[ workspace_id, name ]`.
* `filter_prefix` (Object): If set, return records where the specified field is prefixed by the supplied value. Valid fields are `name`.
* `ids` (String): Comma-separated list of group ids to include in results.
* `include_parent_site_groups` (Boolean): Include groups from the parent site.
* `include_default_workspace_groups` (Boolean): When scoped to a Custom Workspace, include Default Workspace groups that have permissions in that Workspace. Available to Site Administrators, and to Workspace Administrators and Folder Admins in that Workspace when the site shares its Default Workspace directory with Workspaces.


---

## Show Group

```java
HashMap<String, Object> parameters = new HashMap<>();
Group group = Group.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Group ID.


---

## Create Group

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("notes", "example");
parameters.put("user_ids", "1");
parameters.put("admin_ids", "1");
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("ftp_permission", true);
parameters.put("sftp_permission", true);
parameters.put("dav_permission", true);
parameters.put("restapi_permission", true);
parameters.put("s3_compatible_endpoint_permission", true);
parameters.put("desktop_configuration_profile_id", 1L);
parameters.put("integration_centric_profile_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("name", "name");
parameters.put("workspace_id", 0L);
Group group = Group.create(parameters, null);
```

### Parameters

* `notes` (String): Group notes.
* `user_ids` (String): A list of group member user IDs. Users listed in `admin_ids` are also members, even if omitted from this list. If sent as a string, use a comma-delimited list.
* `admin_ids` (String): A list of Group Admin user IDs. Each listed user is also a group member and receives the group's access, even if omitted from `user_ids`. If sent as a string, use a comma-delimited list.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user or Partner assignment overrides it.
* `ftp_permission` (Boolean): If true, users in this group can use FTP to login.  This will override a false value of `ftp_permission` on the user level.
* `sftp_permission` (Boolean): If true, users in this group can use SFTP to login.  This will override a false value of `sftp_permission` on the user level.
* `dav_permission` (Boolean): If true, users in this group can use WebDAV to login.  This will override a false value of `dav_permission` on the user level.
* `restapi_permission` (Boolean): If true, users in this group can use the REST API to login.  This will override a false value of `restapi_permission` on the user level.
* `s3_compatible_endpoint_permission` (Boolean): If true, users in this group can access the S3-compatible endpoint. This will override a false value of `s3_compatible_endpoint_permission` on the user level. Defaults to false.
* `desktop_configuration_profile_id` (Long): Desktop Configuration Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `integration_centric_profile_id` (Long): Integration Centric Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `allowed_ips` (String): A list of allowed IPs if applicable.  Newline delimited
* `name` (String): Required - Group name.
* `workspace_id` (Long): Workspace ID


---

## Update Group

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("notes", "example");
parameters.put("user_ids", "1");
parameters.put("admin_ids", "1");
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("ftp_permission", true);
parameters.put("sftp_permission", true);
parameters.put("dav_permission", true);
parameters.put("restapi_permission", true);
parameters.put("s3_compatible_endpoint_permission", true);
parameters.put("desktop_configuration_profile_id", 1L);
parameters.put("integration_centric_profile_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("name", "owners");
parameters.put("preferred_workspace_id", 1L);
Group group = Group.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Group ID.
* `notes` (String): Group notes.
* `user_ids` (String): A list of group member user IDs. Users listed in `admin_ids` are also members, even if omitted from this list. If sent as a string, use a comma-delimited list.
* `admin_ids` (String): A list of Group Admin user IDs. Each listed user is also a group member and receives the group's access, even if omitted from `user_ids`. If sent as a string, use a comma-delimited list.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user or Partner assignment overrides it.
* `ftp_permission` (Boolean): If true, users in this group can use FTP to login.  This will override a false value of `ftp_permission` on the user level.
* `sftp_permission` (Boolean): If true, users in this group can use SFTP to login.  This will override a false value of `sftp_permission` on the user level.
* `dav_permission` (Boolean): If true, users in this group can use WebDAV to login.  This will override a false value of `dav_permission` on the user level.
* `restapi_permission` (Boolean): If true, users in this group can use the REST API to login.  This will override a false value of `restapi_permission` on the user level.
* `s3_compatible_endpoint_permission` (Boolean): If true, users in this group can access the S3-compatible endpoint. This will override a false value of `s3_compatible_endpoint_permission` on the user level. Defaults to false.
* `desktop_configuration_profile_id` (Long): Desktop Configuration Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `integration_centric_profile_id` (Long): Integration Centric Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `allowed_ips` (String): A list of allowed IPs if applicable.  Newline delimited
* `name` (String): Group name.
* `preferred_workspace_id` (Long): Custom Workspace a new Group member will use as their Preferred Workspace if they have no saved preference. The Group must have a Permission in that Workspace.


---

## Delete Group

```java
HashMap<String, Object> parameters = new HashMap<>();
Group.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - Group ID.


---

## Update Group

```java
Group group = Group.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("notes", "example");
parameters.put("user_ids", "1");
parameters.put("admin_ids", "1");
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("ftp_permission", true);
parameters.put("sftp_permission", true);
parameters.put("dav_permission", true);
parameters.put("restapi_permission", true);
parameters.put("s3_compatible_endpoint_permission", true);
parameters.put("desktop_configuration_profile_id", 1L);
parameters.put("integration_centric_profile_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("name", "owners");
parameters.put("preferred_workspace_id", 1L);
Group result = group.update(parameters);
```

### Parameters

* `id` (Long): Required - Group ID.
* `notes` (String): Group notes.
* `user_ids` (String): A list of group member user IDs. Users listed in `admin_ids` are also members, even if omitted from this list. If sent as a string, use a comma-delimited list.
* `admin_ids` (String): A list of Group Admin user IDs. Each listed user is also a group member and receives the group's access, even if omitted from `user_ids`. If sent as a string, use a comma-delimited list.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user or Partner assignment overrides it.
* `ftp_permission` (Boolean): If true, users in this group can use FTP to login.  This will override a false value of `ftp_permission` on the user level.
* `sftp_permission` (Boolean): If true, users in this group can use SFTP to login.  This will override a false value of `sftp_permission` on the user level.
* `dav_permission` (Boolean): If true, users in this group can use WebDAV to login.  This will override a false value of `dav_permission` on the user level.
* `restapi_permission` (Boolean): If true, users in this group can use the REST API to login.  This will override a false value of `restapi_permission` on the user level.
* `s3_compatible_endpoint_permission` (Boolean): If true, users in this group can access the S3-compatible endpoint. This will override a false value of `s3_compatible_endpoint_permission` on the user level. Defaults to false.
* `desktop_configuration_profile_id` (Long): Desktop Configuration Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `integration_centric_profile_id` (Long): Integration Centric Profile ID assigned to this Group, if any. Users in the Group inherit it unless a direct per-user assignment overrides it.
* `allowed_ips` (String): A list of allowed IPs if applicable.  Newline delimited
* `name` (String): Group name.
* `preferred_workspace_id` (Long): Custom Workspace a new Group member will use as their Preferred Workspace if they have no saved preference. The Group must have a Permission in that Workspace.


---

## Delete Group

```java
Group group = Group.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
group.delete(parameters);
```

### Parameters

* `id` (Long): Required - Group ID.
