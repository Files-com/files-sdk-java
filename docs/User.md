# Files.Models.User

## Example User Object

```
{
  "id": 1,
  "username": "user",
  "admin_group_ids": [
    1
  ],
  "allowed_ips": "10.0.0.0/8\n127.0.0.1",
  "attachments_permission": true,
  "api_keys_count": 1,
  "authenticate_until": "2000-01-01T01:00:00Z",
  "authentication_method": "password",
  "avatar_url": "example",
  "billable": true,
  "billing_permission": false,
  "bypass_site_allowed_ips": false,
  "bypass_user_lifecycle_rules": false,
  "created_at": "2000-01-01T01:00:00Z",
  "dav_permission": true,
  "disabled": true,
  "disabled_expired_or_inactive": true,
  "ai_assistant_personality_id": 1,
  "desktop_configuration_profile_id": 1,
  "integration_centric_profile_id": 1,
  "email": "john.doe@files.com",
  "filesystem_layout": "site_root",
  "first_login_at": "2000-01-01T01:00:00Z",
  "ftp_permission": true,
  "group_ids": "example",
  "header_text": "User-specific message.",
  "language": "en",
  "last_login_at": "2000-01-01T01:00:00Z",
  "last_web_login_at": "2000-01-01T01:00:00Z",
  "last_ftp_login_at": "2000-01-01T01:00:00Z",
  "last_sftp_login_at": "2000-01-01T01:00:00Z",
  "last_dav_login_at": "2000-01-01T01:00:00Z",
  "last_desktop_login_at": "2000-01-01T01:00:00Z",
  "last_restapi_login_at": "2000-01-01T01:00:00Z",
  "last_api_use_at": "2000-01-01T01:00:00Z",
  "last_active_at": "2000-01-01T01:00:00Z",
  "last_protocol_cipher": "example",
  "lockout_expires": "2000-01-01T01:00:00Z",
  "name": "John Doe",
  "company": "ACME Corp.",
  "notes": "Internal notes on this user.",
  "notification_daily_send_time": 18,
  "office_integration_enabled": true,
  "partner_admin": true,
  "partner_id": 1,
  "partner_name": "example",
  "password_set_at": "2000-01-01T01:00:00Z",
  "password_validity_days": 1,
  "primary_group_id": 1,
  "public_keys_count": 1,
  "receive_admin_alerts": true,
  "notify_on_all_site_warnings": true,
  "notify_on_all_sso_failures": true,
  "notify_on_all_user_security_events": true,
  "notify_on_all_pending_work_failures": true,
  "notify_on_all_siem_http_destination_failures": true,
  "notify_on_all_sync_failures": true,
  "notify_on_all_automation_failures": true,
  "notify_on_all_expectation_failures": true,
  "require_2fa": "always_require",
  "require_login_by": "2000-01-01T01:00:00Z",
  "active_2fa": true,
  "require_password_change": true,
  "password_expired": true,
  "responsible_group_id": 1,
  "responsible_user_id": 1,
  "readonly_site_admin": true,
  "restapi_permission": true,
  "s3_compatible_endpoint_permission": true,
  "self_managed": true,
  "sftp_permission": true,
  "site_admin": true,
  "workspace_admin": true,
  "site_id": 1,
  "workspace_id": 1,
  "preferred_workspace_id": 1,
  "skip_welcome_screen": true,
  "ftp_tls_session_reuse_required": "use_system_setting",
  "ssl_required": "always_require",
  "sso_strategy_id": 1,
  "externally_managed": true,
  "tags": "example",
  "time_zone": "Pacific Time (US & Canada)",
  "type_of_2fa": "yubi",
  "type_of_2fa_for_display": "yubi",
  "user_root": "example",
  "user_home": "example",
  "days_remaining_until_password_expire": 1,
  "password_expire_at": "2000-01-01T01:00:00Z"
}
```

* `id` / `id`  (int64): User ID
* `username` / `username`  (string): User's username
* `admin_group_ids` / `adminGroupIds`  (array(int64)): List of group IDs of which this user is an administrator
* `allowed_ips` / `allowedIps`  (string): A list of allowed IPs if applicable.  Newline delimited
* `attachments_permission` / `attachmentsPermission`  (boolean): If `true`, the user can user create Bundles (aka Share Links). Use the bundle permission instead.
* `api_keys_count` / `apiKeysCount`  (int64): Number of API keys associated with this user
* `authenticate_until` / `authenticateUntil`  (date-time): Scheduled Date/Time at which user will be deactivated
* `authentication_method` / `authenticationMethod`  (string): How is this user authenticated?
* `avatar_url` / `avatarUrl`  (string): URL holding the user's avatar
* `billable` / `billable`  (boolean): Is this a billable user record?
* `billing_permission` / `billingPermission`  (boolean): Allow this user to perform operations on the account, payments, and invoices?
* `bypass_site_allowed_ips` / `bypassSiteAllowedIps`  (boolean): Allow this user to skip site-wide IP blacklists?
* `bypass_user_lifecycle_rules` / `bypassUserLifecycleRules`  (boolean): Exempt this user from user lifecycle rules?
* `created_at` / `createdAt`  (date-time): When this user was created
* `dav_permission` / `davPermission`  (boolean): Can the user connect with WebDAV?
* `disabled` / `disabled`  (boolean): Is user disabled? Disabled users cannot log in, and do not count for billing purposes. Users can be automatically disabled after an inactivity period via a Site setting or schedule to be deactivated after specific date.
* `disabled_expired_or_inactive` / `disabledExpiredOrInactive`  (boolean): Computed property that returns true if user disabled or expired or inactive.
* `ai_assistant_personality_id` / `aiAssistantPersonalityId`  (int64): AI Assistant Personality ID assigned directly to this user, if any.
* `desktop_configuration_profile_id` / `desktopConfigurationProfileId`  (int64): Desktop Configuration Profile ID assigned directly to this user, if any.
* `integration_centric_profile_id` / `integrationCentricProfileId`  (int64): Integration Centric Profile ID assigned directly to this user, if any.
* `email` / `email`  (email): User email address
* `filesystem_layout` / `filesystemLayout`  (string): File system layout
* `first_login_at` / `firstLoginAt`  (date-time): User's first login time
* `ftp_permission` / `ftpPermission`  (boolean): Can the user access with FTP/FTPS?
* `group_ids` / `groupIds`  (string): Comma-separated list of group IDs of which this user is a member
* `header_text` / `headerText`  (string): Text to display to the user in the header of the UI
* `language` / `language`  (string): Preferred language
* `last_login_at` / `lastLoginAt`  (date-time): User's most recent login time via any protocol
* `last_web_login_at` / `lastWebLoginAt`  (date-time): User's most recent login time via web
* `last_ftp_login_at` / `lastFtpLoginAt`  (date-time): User's most recent login time via FTP
* `last_sftp_login_at` / `lastSftpLoginAt`  (date-time): User's most recent login time via SFTP
* `last_dav_login_at` / `lastDavLoginAt`  (date-time): User's most recent login time via WebDAV
* `last_desktop_login_at` / `lastDesktopLoginAt`  (date-time): User's most recent login time via Desktop app
* `last_restapi_login_at` / `lastRestapiLoginAt`  (date-time): User's most recent login time via Rest API
* `last_api_use_at` / `lastApiUseAt`  (date-time): User's most recent API use time
* `last_active_at` / `lastActiveAt`  (date-time): User's most recent activity time, which is the latest of most recent login, most recent API use, enablement, or creation
* `last_protocol_cipher` / `lastProtocolCipher`  (string): The most recent protocol and cipher used
* `lockout_expires` / `lockoutExpires`  (date-time): Time in the future that the user will no longer be locked out if applicable
* `name` / `name`  (string): User's full name
* `company` / `company`  (string): User's company
* `notes` / `notes`  (string): Any internal notes on the user
* `notification_daily_send_time` / `notificationDailySendTime`  (int64): Hour of the day at which daily notifications should be sent. Can be in range 0 to 23
* `office_integration_enabled` / `officeIntegrationEnabled`  (boolean): Enable integration with Office for the web?
* `partner_admin` / `partnerAdmin`  (boolean): Is this user a Partner administrator?
* `partner_id` / `partnerId`  (int64): Partner ID if this user belongs to a Partner
* `partner_name` / `partnerName`  (string): Name of the Partner if this user belongs to a Partner
* `password_set_at` / `passwordSetAt`  (date-time): Last time the user's password was set
* `password_validity_days` / `passwordValidityDays`  (int64): Number of days to allow user to use the same password
* `primary_group_id` / `primaryGroupId`  (int64): Primary group ID for Group Admin scoping
* `public_keys_count` / `publicKeysCount`  (int64): Number of public keys associated with this user
* `receive_admin_alerts` / `receiveAdminAlerts`  (boolean): Deprecated. Use notify_on_all_site_warnings and granular failure notification preferences instead.
* `notify_on_all_site_warnings` / `notifyOnAllSiteWarnings`  (boolean): Should the user receive site warnings via email?
* `notify_on_all_sso_failures` / `notifyOnAllSsoFailures`  (boolean): Should the user receive sso/scim/ldap configuration/sync failures via email?
* `notify_on_all_user_security_events` / `notifyOnAllUserSecurityEvents`  (boolean): Should the user receive user security events via email?
* `notify_on_all_pending_work_failures` / `notifyOnAllPendingWorkFailures`  (boolean): Should the user receive pending work failures via email?
* `notify_on_all_siem_http_destination_failures` / `notifyOnAllSiemHttpDestinationFailures`  (boolean): Should the user receive siem failures via email?
* `notify_on_all_sync_failures` / `notifyOnAllSyncFailures`  (boolean): Should the user receive sync failures via email?
* `notify_on_all_automation_failures` / `notifyOnAllAutomationFailures`  (boolean): Should the user receive automation failures via email?
* `notify_on_all_expectation_failures` / `notifyOnAllExpectationFailures`  (boolean): Should the user receive expectation failures and misses via email?
* `require_2fa` / `require2fa`  (string): 2FA required setting. `use_system_setting` uses the site-wide setting, including SSO exemptions. `always_require` and `never_require` override the site-wide setting when user-level overrides are allowed.
* `require_login_by` / `requireLoginBy`  (date-time): Require user to login by specified date otherwise it will be disabled.
* `active_2fa` / `active2fa`  (boolean): Is 2fa active for the user?
* `require_password_change` / `requirePasswordChange`  (boolean): Is a password change required upon next user login?
* `password_expired` / `passwordExpired`  (boolean): Is user's password expired?
* `responsible_group_id` / `responsibleGroupId`  (int64): ID of the internal Group responsible for this Partner User, overriding the Partner default.
* `responsible_user_id` / `responsibleUserId`  (int64): ID of the internal User responsible for this Partner User, overriding the Partner default.
* `readonly_site_admin` / `readonlySiteAdmin`  (boolean): Is the user an allowed to view all (non-billing) site configuration for this site?
* `restapi_permission` / `restapiPermission`  (boolean): Can this user access the Web app, Desktop app, SDKs, or REST API?  (All of these tools use the API internally, so this is one unified permission set.)
* `s3_compatible_endpoint_permission` / `s3CompatibleEndpointPermission`  (boolean): Can the user access the S3-compatible endpoint? Defaults to true.
* `self_managed` / `selfManaged`  (boolean): Does this user manage it's own credentials or is it a shared/bot user?
* `sftp_permission` / `sftpPermission`  (boolean): Can the user access with SFTP?
* `site_admin` / `siteAdmin`  (boolean): Is the user an administrator for this site?
* `workspace_admin` / `workspaceAdmin`  (boolean): Whether the user is an administrator of their own Custom Workspace. Does not reflect administration granted through Permissions.
* `site_id` / `siteId`  (int64): Site ID
* `workspace_id` / `workspaceId`  (int64): ID of the Workspace the user belongs to. 0 is the Default Workspace.
* `preferred_workspace_id` / `preferredWorkspaceId`  (int64): Workspace ID the user should land in by default when more than one Workspace is available.
* `skip_welcome_screen` / `skipWelcomeScreen`  (boolean): Skip Welcome page in the UI?
* `ftp_tls_session_reuse_required` / `ftpTlsSessionReuseRequired`  (string): FTP TLS session reuse requirement: use_system_setting, always_require, or never_require
* `ssl_required` / `sslRequired`  (string): SSL required setting
* `sso_strategy_id` / `ssoStrategyId`  (int64): SSO (Single Sign On) strategy ID for the user, if applicable.
* `externally_managed` / `externallyManaged`  (boolean): Is this user managed by a SsoStrategy?
* `tags` / `tags`  (string): Comma-separated list of Tags for this user. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `time_zone` / `timeZone`  (string): User time zone
* `type_of_2fa` / `typeOf2fa`  (string): Type(s) of 2FA methods in use, for programmatic use.  Will be either `sms`, `totp`, `webauthn`, `yubi`, `email`, or multiple values sorted alphabetically and joined by an underscore.  Does not specify whether user has more than one of a given method.
* `type_of_2fa_for_display` / `typeOf2faForDisplay`  (string): Type(s) of 2FA methods in use, formatted for displaying in the UI.  Unlike `type_of_2fa`, this value will make clear when a user has more than 1 of the same type of method.
* `user_root` / `userRoot`  (string): If filesystem layout is user_root, this path is the root path the user is fixed to for all interfaces. If the filesystem layout is site_root or partner_root, this acts as a root folder only for FTP and SFTP (SFTP applicability also requires a site-wide setting to be set). For partner_root layout, this path is relative to the Partner root folder for all callers and blank opts out of an additional protocol root. In this situation, this path is not applied to the API, Desktop, or Web interface.
* `user_home` / `userHome`  (string): Home folder for FTP/SFTP. For users with the partner_root filesystem layout, this path is relative to the Partner root folder. In all other cases, it is an absolute path. Only applies to FTP and SFTP, and not any other interface.
* `days_remaining_until_password_expire` / `daysRemainingUntilPasswordExpire`  (int64): Number of days remaining until password expires
* `password_expire_at` / `passwordExpireAt`  (date-time): Password expiration datetime
* `avatar_file` / `avatarFile`  (file): An image file for your user avatar.
* `avatar_delete` / `avatarDelete`  (boolean): If true, the avatar will be deleted.
* `change_password` / `changePassword`  (string): Used for changing a password on an existing user.
* `change_password_confirmation` / `changePasswordConfirmation`  (string): Optional, but if provided, we will ensure that it matches the value sent in `change_password`.
* `grant_permission` / `grantPermission`  (string): Permission to grant on the User Root upon creation, or on the Workspace root when the User Root is blank. For the Default Workspace, a blank User Root uses the site root. `admin` on a Custom Workspace's root grants Workspace Administrator access; on a subfolder it grants Folder Admin access. Can be blank or `admin`, `full`, `read`, `write`, `list`, `read+write`, `list+write`, or `history`.
* `group_id` / `groupId`  (int64): Group ID to associate this user with.
* `imported_password_hash` / `importedPasswordHash`  (string): Pre-calculated hash of the user's password. If supplied, this will be used to authenticate the user on first login. Supported hash methods are MD5, SHA1, and SHA256.
* `password` / `password`  (string): User password.
* `password_confirmation` / `passwordConfirmation`  (string): Optional, but if provided, we will ensure that it matches the value sent in `password`.
* `announcements_read` / `announcementsRead`  (boolean): Signifies that the user has read all the announcements in the UI.
* `clear_2fa` / `clear2fa`  (boolean): If true when changing authentication_method from `password` to `sso`, remove all two-factor methods; ignored in all other cases. Whenever this is true and the user has a two-factor method whose setup is complete, the request requires re-authentication.
* `convert_to_partner_user` / `convertToPartnerUser`  (boolean): Required when assigning a Partner to an existing non-Partner user. If true, convert the user by assigning the partner_id provided.


---

## List Users

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("include_parent_site_users", false);
parameters.put("include_default_workspace_users", false);
ListIterator<User> users = User.list(parameters, null);
```

### Parameters

* `cursor` (String): Used for pagination.  When a list request has more records available, cursors are provided in the response headers `X-Files-Cursor-Next` and `X-Files-Cursor-Prev`.  Send one of those cursor value here to resume an existing list from the next available record.  Note: many of our SDKs have iterator methods that will automatically handle cursor-based pagination.
* `per_page` (Long): Number of records to show per page.  (Max: 10000, 1,000 or less is recommended).
* `sort_by` (Object): If set, sort records by the specified field in either `asc` or `desc` direction. Valid fields are `site_id`, `company`, `name`, `email`, `username`, `workspace_id`, `last_desktop_login_at`, `authenticate_until`, `last_login_at`, `site_admin`, `disabled`, `password_validity_days`, `ssl_required` or `ftp_tls_session_reuse_required`.
* `filter` (Object): If set, return records where the specified field is equal to the supplied value. Valid fields are `username`, `name`, `email`, `company`, `site_admin`, `password_validity_days`, `ssl_required`, `ftp_tls_session_reuse_required`, `last_login_at`, `authenticate_until`, `not_site_admin`, `disabled`, `partner_id`, `primary_group_id` or `workspace_id`. Valid field combinations are `[ site_admin, username ]`, `[ not_site_admin, username ]`, `[ workspace_id, username ]`, `[ company, name ]`, `[ workspace_id, name ]`, `[ workspace_id, email ]`, `[ workspace_id, company ]`, `[ workspace_id, site_admin ]`, `[ workspace_id, not_site_admin ]`, `[ workspace_id, disabled ]`, `[ workspace_id, partner_id ]`, `[ workspace_id, site_admin, username ]`, `[ workspace_id, not_site_admin, username ]`, `[ workspace_id, disabled, username ]`, `[ workspace_id, partner_id, username ]` or `[ workspace_id, company, name ]`.
* `filter_gt` (Object): If set, return records where the specified field is greater than the supplied value. Valid fields are `password_validity_days`, `last_login_at` or `authenticate_until`.
* `filter_gteq` (Object): If set, return records where the specified field is greater than or equal the supplied value. Valid fields are `password_validity_days`, `last_login_at` or `authenticate_until`.
* `filter_prefix` (Object): If set, return records where the specified field is prefixed by the supplied value. Valid fields are `username`, `name`, `email` or `company`. Valid field combinations are `[ company, name ]`.
* `filter_lt` (Object): If set, return records where the specified field is less than the supplied value. Valid fields are `password_validity_days`, `last_login_at` or `authenticate_until`.
* `filter_lteq` (Object): If set, return records where the specified field is less than or equal the supplied value. Valid fields are `password_validity_days`, `last_login_at` or `authenticate_until`.
* `ids` (String): comma-separated list of User IDs
* `include_parent_site_users` (Boolean): Include users from the parent site.
* `include_default_workspace_users` (Boolean): When scoped to a Custom Workspace, include Default Workspace users who have permissions in that Workspace. Available to Site Administrators, and to Workspace Administrators and Folder Admins in that Workspace when the site shares its Default Workspace directory with Workspaces.
* `search` (String): Searches for partial matches of name, username, or email.


---

## Show User

```java
HashMap<String, Object> parameters = new HashMap<>();
User user = User.find(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Create User

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("avatar_delete", false);
parameters.put("email", "john.doe@files.com");
parameters.put("group_id", 1L);
parameters.put("group_ids", "example");
parameters.put("announcements_read", false);
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("attachments_permission", true);
parameters.put("authenticate_until", "2000-01-01T01:00:00Z");
parameters.put("authentication_method", "password");
parameters.put("billing_permission", false);
parameters.put("bypass_user_lifecycle_rules", false);
parameters.put("bypass_site_allowed_ips", false);
parameters.put("dav_permission", true);
parameters.put("desktop_configuration_profile_id", 1L);
parameters.put("preferred_workspace_id", 1L);
parameters.put("disabled", true);
parameters.put("filesystem_layout", "site_root");
parameters.put("ftp_permission", true);
parameters.put("header_text", "User-specific message.");
parameters.put("integration_centric_profile_id", 1L);
parameters.put("language", "en");
parameters.put("notification_daily_send_time", 18L);
parameters.put("name", "John Doe");
parameters.put("company", "ACME Corp.");
parameters.put("notes", "Internal notes on this user.");
parameters.put("office_integration_enabled", true);
parameters.put("partner_admin", true);
parameters.put("partner_id", 1L);
parameters.put("password_validity_days", 1L);
parameters.put("primary_group_id", 1L);
parameters.put("readonly_site_admin", true);
parameters.put("receive_admin_alerts", true);
parameters.put("notify_on_all_site_warnings", true);
parameters.put("notify_on_all_sso_failures", true);
parameters.put("notify_on_all_user_security_events", true);
parameters.put("notify_on_all_pending_work_failures", true);
parameters.put("notify_on_all_siem_http_destination_failures", true);
parameters.put("notify_on_all_sync_failures", true);
parameters.put("notify_on_all_automation_failures", true);
parameters.put("notify_on_all_expectation_failures", true);
parameters.put("require_login_by", "2000-01-01T01:00:00Z");
parameters.put("require_password_change", true);
parameters.put("responsible_group_id", 1L);
parameters.put("responsible_user_id", 1L);
parameters.put("restapi_permission", true);
parameters.put("s3_compatible_endpoint_permission", true);
parameters.put("self_managed", true);
parameters.put("sftp_permission", true);
parameters.put("site_admin", true);
parameters.put("skip_welcome_screen", true);
parameters.put("ssl_required", "always_require");
parameters.put("ftp_tls_session_reuse_required", "use_system_setting");
parameters.put("sso_strategy_id", 1L);
parameters.put("require_2fa", "always_require");
parameters.put("tags", "example");
parameters.put("time_zone", "Pacific Time (US & Canada)");
parameters.put("user_root", "example");
parameters.put("user_home", "example");
parameters.put("workspace_admin", true);
parameters.put("username", "user");
parameters.put("workspace_id", 1L);
User user = User.create(parameters, null);
```

### Parameters

* `avatar_file` (byte[] or Attachment): An image file for your user avatar.
* `avatar_delete` (Boolean): If true, the avatar will be deleted.
* `change_password` (String): Used for changing a password on an existing user.
* `change_password_confirmation` (String): Optional, but if provided, we will ensure that it matches the value sent in `change_password`.
* `email` (String): User's email.
* `grant_permission` (String): Permission to grant on the User Root upon creation, or on the Workspace root when the User Root is blank. For the Default Workspace, a blank User Root uses the site root. `admin` on a Custom Workspace's root grants Workspace Administrator access; on a subfolder it grants Folder Admin access. Can be blank or `admin`, `full`, `read`, `write`, `list`, `read+write`, `list+write`, or `history`.
* `group_id` (Long): Group ID to associate this user with.
* `group_ids` (String): A list of group ids to associate this user with.  Comma delimited.
* `imported_password_hash` (String): Pre-calculated hash of the user's password. If supplied, this will be used to authenticate the user on first login. Supported hash methods are MD5, SHA1, and SHA256.
* `password` (String): User password.
* `password_confirmation` (String): Optional, but if provided, we will ensure that it matches the value sent in `password`.
* `announcements_read` (Boolean): Signifies that the user has read all the announcements in the UI.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned directly to this user, if any.
* `allowed_ips` (String): A list of allowed IPs if applicable.  Newline delimited
* `attachments_permission` (Boolean): DEPRECATED: If `true`, the user can user create Bundles (aka Share Links). Use the bundle permission instead.
* `authenticate_until` (String): Scheduled Date/Time at which user will be deactivated
* `authentication_method` (String): How is this user authenticated?
* `billing_permission` (Boolean): Allow this user to perform operations on the account, payments, and invoices?
* `bypass_user_lifecycle_rules` (Boolean): Exempt this user from user lifecycle rules?
* `bypass_site_allowed_ips` (Boolean): Allow this user to skip site-wide IP blacklists?
* `dav_permission` (Boolean): Can the user connect with WebDAV?
* `desktop_configuration_profile_id` (Long): Desktop Configuration Profile ID assigned directly to this user, if any.
* `preferred_workspace_id` (Long): Workspace ID the user should land in by default when more than one Workspace is available.
* `disabled` (Boolean): Is user disabled? Disabled users cannot log in, and do not count for billing purposes. Users can be automatically disabled after an inactivity period via a Site setting or schedule to be deactivated after specific date.
* `filesystem_layout` (String): File system layout
* `ftp_permission` (Boolean): Can the user access with FTP/FTPS?
* `header_text` (String): Text to display to the user in the header of the UI
* `integration_centric_profile_id` (Long): Integration Centric Profile ID assigned directly to this user, if any.
* `language` (String): Preferred language
* `notification_daily_send_time` (Long): Hour of the day at which daily notifications should be sent. Can be in range 0 to 23
* `name` (String): User's full name
* `company` (String): User's company
* `notes` (String): Any internal notes on the user
* `office_integration_enabled` (Boolean): Enable integration with Office for the web?
* `partner_admin` (Boolean): Is this user a Partner administrator?
* `partner_id` (Long): Partner ID if this user belongs to a Partner
* `password_validity_days` (Long): Number of days to allow user to use the same password
* `primary_group_id` (Long): Primary group ID for Group Admin scoping
* `readonly_site_admin` (Boolean): Is the user an allowed to view all (non-billing) site configuration for this site?
* `receive_admin_alerts` (Boolean): Deprecated. Use notify_on_all_site_warnings and granular failure notification preferences instead.
* `notify_on_all_site_warnings` (Boolean): Should the user receive site warnings via email?
* `notify_on_all_sso_failures` (Boolean): Should the user receive sso/scim/ldap configuration/sync failures via email?
* `notify_on_all_user_security_events` (Boolean): Should the user receive user security events via email?
* `notify_on_all_pending_work_failures` (Boolean): Should the user receive pending work failures via email?
* `notify_on_all_siem_http_destination_failures` (Boolean): Should the user receive siem failures via email?
* `notify_on_all_sync_failures` (Boolean): Should the user receive sync failures via email?
* `notify_on_all_automation_failures` (Boolean): Should the user receive automation failures via email?
* `notify_on_all_expectation_failures` (Boolean): Should the user receive expectation failures and misses via email?
* `require_login_by` (String): Require user to login by specified date otherwise it will be disabled.
* `require_password_change` (Boolean): Is a password change required upon next user login?
* `responsible_group_id` (Long): ID of the internal Group responsible for this Partner User, overriding the Partner default.
* `responsible_user_id` (Long): ID of the internal User responsible for this Partner User, overriding the Partner default.
* `restapi_permission` (Boolean): Can this user access the Web app, Desktop app, SDKs, or REST API?  (All of these tools use the API internally, so this is one unified permission set.)
* `s3_compatible_endpoint_permission` (Boolean): Can the user access the S3-compatible endpoint? Defaults to true.
* `self_managed` (Boolean): Does this user manage it's own credentials or is it a shared/bot user?
* `sftp_permission` (Boolean): Can the user access with SFTP?
* `site_admin` (Boolean): Is the user an administrator for this site?
* `skip_welcome_screen` (Boolean): Skip Welcome page in the UI?
* `ssl_required` (String): SSL required setting
* `ftp_tls_session_reuse_required` (String): FTP TLS session reuse requirement: use_system_setting, always_require, or never_require
* `sso_strategy_id` (Long): SSO (Single Sign On) strategy ID for the user, if applicable.
* `require_2fa` (String): 2FA required setting. `use_system_setting` uses the site-wide setting, including SSO exemptions. `always_require` and `never_require` override the site-wide setting when user-level overrides are allowed.
* `tags` (String): Comma-separated list of Tags for this user. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `time_zone` (String): User time zone
* `user_root` (String): If filesystem layout is user_root, this path is the root path the user is fixed to for all interfaces. If the filesystem layout is site_root or partner_root, this acts as a root folder only for FTP and SFTP (SFTP applicability also requires a site-wide setting to be set). For partner_root layout, this path is relative to the Partner root folder for all callers and blank opts out of an additional protocol root. In this situation, this path is not applied to the API, Desktop, or Web interface.
* `user_home` (String): Home folder for FTP/SFTP. For users with the partner_root filesystem layout, this path is relative to the Partner root folder. In all other cases, it is an absolute path. Only applies to FTP and SFTP, and not any other interface.
* `workspace_admin` (Boolean): Whether the user is an administrator of their own Custom Workspace. Does not reflect administration granted through Permissions.
* `username` (String): Required - User's username
* `workspace_id` (Long): ID of the Workspace the user belongs to. 0 is the Default Workspace.


---

## Trigger 2FA Reset process for user who has lost access to their existing 2FA methods

```java
HashMap<String, Object> parameters = new HashMap<>();
User.user2faReset(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Resend user welcome email

```java
HashMap<String, Object> parameters = new HashMap<>();
User.resendWelcomeEmail(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Unlock user who has been locked out due to failed logins

```java
HashMap<String, Object> parameters = new HashMap<>();
User.unlock(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Update User

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("avatar_delete", false);
parameters.put("email", "john.doe@files.com");
parameters.put("group_id", 1L);
parameters.put("group_ids", "example");
parameters.put("announcements_read", false);
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("attachments_permission", true);
parameters.put("authenticate_until", "2000-01-01T01:00:00Z");
parameters.put("authentication_method", "password");
parameters.put("billing_permission", false);
parameters.put("bypass_user_lifecycle_rules", false);
parameters.put("bypass_site_allowed_ips", false);
parameters.put("dav_permission", true);
parameters.put("desktop_configuration_profile_id", 1L);
parameters.put("preferred_workspace_id", 1L);
parameters.put("disabled", true);
parameters.put("filesystem_layout", "site_root");
parameters.put("ftp_permission", true);
parameters.put("header_text", "User-specific message.");
parameters.put("integration_centric_profile_id", 1L);
parameters.put("language", "en");
parameters.put("notification_daily_send_time", 18L);
parameters.put("name", "John Doe");
parameters.put("company", "ACME Corp.");
parameters.put("notes", "Internal notes on this user.");
parameters.put("office_integration_enabled", true);
parameters.put("partner_admin", true);
parameters.put("partner_id", 1L);
parameters.put("password_validity_days", 1L);
parameters.put("primary_group_id", 1L);
parameters.put("readonly_site_admin", true);
parameters.put("receive_admin_alerts", true);
parameters.put("notify_on_all_site_warnings", true);
parameters.put("notify_on_all_sso_failures", true);
parameters.put("notify_on_all_user_security_events", true);
parameters.put("notify_on_all_pending_work_failures", true);
parameters.put("notify_on_all_siem_http_destination_failures", true);
parameters.put("notify_on_all_sync_failures", true);
parameters.put("notify_on_all_automation_failures", true);
parameters.put("notify_on_all_expectation_failures", true);
parameters.put("require_login_by", "2000-01-01T01:00:00Z");
parameters.put("require_password_change", true);
parameters.put("responsible_group_id", 1L);
parameters.put("responsible_user_id", 1L);
parameters.put("restapi_permission", true);
parameters.put("s3_compatible_endpoint_permission", true);
parameters.put("self_managed", true);
parameters.put("sftp_permission", true);
parameters.put("site_admin", true);
parameters.put("skip_welcome_screen", true);
parameters.put("ssl_required", "always_require");
parameters.put("ftp_tls_session_reuse_required", "use_system_setting");
parameters.put("sso_strategy_id", 1L);
parameters.put("require_2fa", "always_require");
parameters.put("tags", "example");
parameters.put("time_zone", "Pacific Time (US & Canada)");
parameters.put("user_root", "example");
parameters.put("user_home", "example");
parameters.put("workspace_admin", true);
parameters.put("username", "user");
parameters.put("workspace_id", 1L);
parameters.put("clear_2fa", false);
parameters.put("convert_to_partner_user", false);
User user = User.update(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - User ID.
* `avatar_file` (byte[] or Attachment): An image file for your user avatar.
* `avatar_delete` (Boolean): If true, the avatar will be deleted.
* `change_password` (String): Used for changing a password on an existing user.
* `change_password_confirmation` (String): Optional, but if provided, we will ensure that it matches the value sent in `change_password`.
* `email` (String): User's email.
* `grant_permission` (String): Permission to grant on the User Root upon creation, or on the Workspace root when the User Root is blank. For the Default Workspace, a blank User Root uses the site root. `admin` on a Custom Workspace's root grants Workspace Administrator access; on a subfolder it grants Folder Admin access. Can be blank or `admin`, `full`, `read`, `write`, `list`, `read+write`, `list+write`, or `history`.
* `group_id` (Long): Group ID to associate this user with.
* `group_ids` (String): A list of group ids to associate this user with.  Comma delimited.
* `imported_password_hash` (String): Pre-calculated hash of the user's password. If supplied, this will be used to authenticate the user on first login. Supported hash methods are MD5, SHA1, and SHA256.
* `password` (String): User password.
* `password_confirmation` (String): Optional, but if provided, we will ensure that it matches the value sent in `password`.
* `announcements_read` (Boolean): Signifies that the user has read all the announcements in the UI.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned directly to this user, if any.
* `allowed_ips` (String): A list of allowed IPs if applicable.  Newline delimited
* `attachments_permission` (Boolean): DEPRECATED: If `true`, the user can user create Bundles (aka Share Links). Use the bundle permission instead.
* `authenticate_until` (String): Scheduled Date/Time at which user will be deactivated
* `authentication_method` (String): How is this user authenticated?
* `billing_permission` (Boolean): Allow this user to perform operations on the account, payments, and invoices?
* `bypass_user_lifecycle_rules` (Boolean): Exempt this user from user lifecycle rules?
* `bypass_site_allowed_ips` (Boolean): Allow this user to skip site-wide IP blacklists?
* `dav_permission` (Boolean): Can the user connect with WebDAV?
* `desktop_configuration_profile_id` (Long): Desktop Configuration Profile ID assigned directly to this user, if any.
* `preferred_workspace_id` (Long): Workspace ID the user should land in by default when more than one Workspace is available.
* `disabled` (Boolean): Is user disabled? Disabled users cannot log in, and do not count for billing purposes. Users can be automatically disabled after an inactivity period via a Site setting or schedule to be deactivated after specific date.
* `filesystem_layout` (String): File system layout
* `ftp_permission` (Boolean): Can the user access with FTP/FTPS?
* `header_text` (String): Text to display to the user in the header of the UI
* `integration_centric_profile_id` (Long): Integration Centric Profile ID assigned directly to this user, if any.
* `language` (String): Preferred language
* `notification_daily_send_time` (Long): Hour of the day at which daily notifications should be sent. Can be in range 0 to 23
* `name` (String): User's full name
* `company` (String): User's company
* `notes` (String): Any internal notes on the user
* `office_integration_enabled` (Boolean): Enable integration with Office for the web?
* `partner_admin` (Boolean): Is this user a Partner administrator?
* `partner_id` (Long): Partner ID if this user belongs to a Partner
* `password_validity_days` (Long): Number of days to allow user to use the same password
* `primary_group_id` (Long): Primary group ID for Group Admin scoping
* `readonly_site_admin` (Boolean): Is the user an allowed to view all (non-billing) site configuration for this site?
* `receive_admin_alerts` (Boolean): Deprecated. Use notify_on_all_site_warnings and granular failure notification preferences instead.
* `notify_on_all_site_warnings` (Boolean): Should the user receive site warnings via email?
* `notify_on_all_sso_failures` (Boolean): Should the user receive sso/scim/ldap configuration/sync failures via email?
* `notify_on_all_user_security_events` (Boolean): Should the user receive user security events via email?
* `notify_on_all_pending_work_failures` (Boolean): Should the user receive pending work failures via email?
* `notify_on_all_siem_http_destination_failures` (Boolean): Should the user receive siem failures via email?
* `notify_on_all_sync_failures` (Boolean): Should the user receive sync failures via email?
* `notify_on_all_automation_failures` (Boolean): Should the user receive automation failures via email?
* `notify_on_all_expectation_failures` (Boolean): Should the user receive expectation failures and misses via email?
* `require_login_by` (String): Require user to login by specified date otherwise it will be disabled.
* `require_password_change` (Boolean): Is a password change required upon next user login?
* `responsible_group_id` (Long): ID of the internal Group responsible for this Partner User, overriding the Partner default.
* `responsible_user_id` (Long): ID of the internal User responsible for this Partner User, overriding the Partner default.
* `restapi_permission` (Boolean): Can this user access the Web app, Desktop app, SDKs, or REST API?  (All of these tools use the API internally, so this is one unified permission set.)
* `s3_compatible_endpoint_permission` (Boolean): Can the user access the S3-compatible endpoint? Defaults to true.
* `self_managed` (Boolean): Does this user manage it's own credentials or is it a shared/bot user?
* `sftp_permission` (Boolean): Can the user access with SFTP?
* `site_admin` (Boolean): Is the user an administrator for this site?
* `skip_welcome_screen` (Boolean): Skip Welcome page in the UI?
* `ssl_required` (String): SSL required setting
* `ftp_tls_session_reuse_required` (String): FTP TLS session reuse requirement: use_system_setting, always_require, or never_require
* `sso_strategy_id` (Long): SSO (Single Sign On) strategy ID for the user, if applicable.
* `require_2fa` (String): 2FA required setting. `use_system_setting` uses the site-wide setting, including SSO exemptions. `always_require` and `never_require` override the site-wide setting when user-level overrides are allowed.
* `tags` (String): Comma-separated list of Tags for this user. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `time_zone` (String): User time zone
* `user_root` (String): If filesystem layout is user_root, this path is the root path the user is fixed to for all interfaces. If the filesystem layout is site_root or partner_root, this acts as a root folder only for FTP and SFTP (SFTP applicability also requires a site-wide setting to be set). For partner_root layout, this path is relative to the Partner root folder for all callers and blank opts out of an additional protocol root. In this situation, this path is not applied to the API, Desktop, or Web interface.
* `user_home` (String): Home folder for FTP/SFTP. For users with the partner_root filesystem layout, this path is relative to the Partner root folder. In all other cases, it is an absolute path. Only applies to FTP and SFTP, and not any other interface.
* `workspace_admin` (Boolean): Whether the user is an administrator of their own Custom Workspace. Does not reflect administration granted through Permissions.
* `username` (String): User's username
* `workspace_id` (Long): Workspace ID. Only Site Administrators can change this field. Values supplied by Workspace Administrators, Group Administrators, or other non-Site Administrators using `/user` are ignored.
* `clear_2fa` (Boolean): If true when changing authentication_method from `password` to `sso`, remove all two-factor methods; ignored in all other cases. Whenever this is true and the user has a two-factor method whose setup is complete, the request requires re-authentication.
* `convert_to_partner_user` (Boolean): Required when assigning a Partner to an existing non-Partner user. If true, convert the user by assigning the partner_id provided.


---

## Delete User

```java
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("new_owner_id", 1L);
parameters.put("revoke_bundles", false);
User.delete(1L, parameters, null);
```

### Parameters

* `id` (Long): Required - User ID.
* `new_owner_id` (Long): Provide a User ID here to transfer ownership of certain resources such as Automations and Share Links (Bundles) to that new user.
* `revoke_bundles` (Boolean): If true, revokes all Share Links owned by the deleted user in every Workspace and Child Site, in the background. Cannot be used with `new_owner_id`.


---

## Trigger 2FA Reset process for user who has lost access to their existing 2FA methods

```java
User user = User.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
user.user2faReset(parameters);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Resend user welcome email

```java
User user = User.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
user.resendWelcomeEmail(parameters);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Unlock user who has been locked out due to failed logins

```java
User user = User.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
user.unlock(parameters);
```

### Parameters

* `id` (Long): Required - User ID.


---

## Update User

```java
User user = User.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("avatar_delete", false);
parameters.put("email", "john.doe@files.com");
parameters.put("group_id", 1L);
parameters.put("group_ids", "example");
parameters.put("announcements_read", false);
parameters.put("ai_assistant_personality_id", 1L);
parameters.put("allowed_ips", "10.0.0.0/8\n127.0.0.1");
parameters.put("attachments_permission", true);
parameters.put("authenticate_until", "2000-01-01T01:00:00Z");
parameters.put("authentication_method", "password");
parameters.put("billing_permission", false);
parameters.put("bypass_user_lifecycle_rules", false);
parameters.put("bypass_site_allowed_ips", false);
parameters.put("dav_permission", true);
parameters.put("desktop_configuration_profile_id", 1L);
parameters.put("preferred_workspace_id", 1L);
parameters.put("disabled", true);
parameters.put("filesystem_layout", "site_root");
parameters.put("ftp_permission", true);
parameters.put("header_text", "User-specific message.");
parameters.put("integration_centric_profile_id", 1L);
parameters.put("language", "en");
parameters.put("notification_daily_send_time", 18L);
parameters.put("name", "John Doe");
parameters.put("company", "ACME Corp.");
parameters.put("notes", "Internal notes on this user.");
parameters.put("office_integration_enabled", true);
parameters.put("partner_admin", true);
parameters.put("partner_id", 1L);
parameters.put("password_validity_days", 1L);
parameters.put("primary_group_id", 1L);
parameters.put("readonly_site_admin", true);
parameters.put("receive_admin_alerts", true);
parameters.put("notify_on_all_site_warnings", true);
parameters.put("notify_on_all_sso_failures", true);
parameters.put("notify_on_all_user_security_events", true);
parameters.put("notify_on_all_pending_work_failures", true);
parameters.put("notify_on_all_siem_http_destination_failures", true);
parameters.put("notify_on_all_sync_failures", true);
parameters.put("notify_on_all_automation_failures", true);
parameters.put("notify_on_all_expectation_failures", true);
parameters.put("require_login_by", "2000-01-01T01:00:00Z");
parameters.put("require_password_change", true);
parameters.put("responsible_group_id", 1L);
parameters.put("responsible_user_id", 1L);
parameters.put("restapi_permission", true);
parameters.put("s3_compatible_endpoint_permission", true);
parameters.put("self_managed", true);
parameters.put("sftp_permission", true);
parameters.put("site_admin", true);
parameters.put("skip_welcome_screen", true);
parameters.put("ssl_required", "always_require");
parameters.put("ftp_tls_session_reuse_required", "use_system_setting");
parameters.put("sso_strategy_id", 1L);
parameters.put("require_2fa", "always_require");
parameters.put("tags", "example");
parameters.put("time_zone", "Pacific Time (US & Canada)");
parameters.put("user_root", "example");
parameters.put("user_home", "example");
parameters.put("workspace_admin", true);
parameters.put("username", "user");
parameters.put("workspace_id", 1L);
parameters.put("clear_2fa", false);
parameters.put("convert_to_partner_user", false);
User result = user.update(parameters);
```

### Parameters

* `id` (Long): Required - User ID.
* `avatar_file` (byte[] or Attachment): An image file for your user avatar.
* `avatar_delete` (Boolean): If true, the avatar will be deleted.
* `change_password` (String): Used for changing a password on an existing user.
* `change_password_confirmation` (String): Optional, but if provided, we will ensure that it matches the value sent in `change_password`.
* `email` (String): User's email.
* `grant_permission` (String): Permission to grant on the User Root upon creation, or on the Workspace root when the User Root is blank. For the Default Workspace, a blank User Root uses the site root. `admin` on a Custom Workspace's root grants Workspace Administrator access; on a subfolder it grants Folder Admin access. Can be blank or `admin`, `full`, `read`, `write`, `list`, `read+write`, `list+write`, or `history`.
* `group_id` (Long): Group ID to associate this user with.
* `group_ids` (String): A list of group ids to associate this user with.  Comma delimited.
* `imported_password_hash` (String): Pre-calculated hash of the user's password. If supplied, this will be used to authenticate the user on first login. Supported hash methods are MD5, SHA1, and SHA256.
* `password` (String): User password.
* `password_confirmation` (String): Optional, but if provided, we will ensure that it matches the value sent in `password`.
* `announcements_read` (Boolean): Signifies that the user has read all the announcements in the UI.
* `ai_assistant_personality_id` (Long): AI Assistant Personality ID assigned directly to this user, if any.
* `allowed_ips` (String): A list of allowed IPs if applicable.  Newline delimited
* `attachments_permission` (Boolean): DEPRECATED: If `true`, the user can user create Bundles (aka Share Links). Use the bundle permission instead.
* `authenticate_until` (String): Scheduled Date/Time at which user will be deactivated
* `authentication_method` (String): How is this user authenticated?
* `billing_permission` (Boolean): Allow this user to perform operations on the account, payments, and invoices?
* `bypass_user_lifecycle_rules` (Boolean): Exempt this user from user lifecycle rules?
* `bypass_site_allowed_ips` (Boolean): Allow this user to skip site-wide IP blacklists?
* `dav_permission` (Boolean): Can the user connect with WebDAV?
* `desktop_configuration_profile_id` (Long): Desktop Configuration Profile ID assigned directly to this user, if any.
* `preferred_workspace_id` (Long): Workspace ID the user should land in by default when more than one Workspace is available.
* `disabled` (Boolean): Is user disabled? Disabled users cannot log in, and do not count for billing purposes. Users can be automatically disabled after an inactivity period via a Site setting or schedule to be deactivated after specific date.
* `filesystem_layout` (String): File system layout
* `ftp_permission` (Boolean): Can the user access with FTP/FTPS?
* `header_text` (String): Text to display to the user in the header of the UI
* `integration_centric_profile_id` (Long): Integration Centric Profile ID assigned directly to this user, if any.
* `language` (String): Preferred language
* `notification_daily_send_time` (Long): Hour of the day at which daily notifications should be sent. Can be in range 0 to 23
* `name` (String): User's full name
* `company` (String): User's company
* `notes` (String): Any internal notes on the user
* `office_integration_enabled` (Boolean): Enable integration with Office for the web?
* `partner_admin` (Boolean): Is this user a Partner administrator?
* `partner_id` (Long): Partner ID if this user belongs to a Partner
* `password_validity_days` (Long): Number of days to allow user to use the same password
* `primary_group_id` (Long): Primary group ID for Group Admin scoping
* `readonly_site_admin` (Boolean): Is the user an allowed to view all (non-billing) site configuration for this site?
* `receive_admin_alerts` (Boolean): Deprecated. Use notify_on_all_site_warnings and granular failure notification preferences instead.
* `notify_on_all_site_warnings` (Boolean): Should the user receive site warnings via email?
* `notify_on_all_sso_failures` (Boolean): Should the user receive sso/scim/ldap configuration/sync failures via email?
* `notify_on_all_user_security_events` (Boolean): Should the user receive user security events via email?
* `notify_on_all_pending_work_failures` (Boolean): Should the user receive pending work failures via email?
* `notify_on_all_siem_http_destination_failures` (Boolean): Should the user receive siem failures via email?
* `notify_on_all_sync_failures` (Boolean): Should the user receive sync failures via email?
* `notify_on_all_automation_failures` (Boolean): Should the user receive automation failures via email?
* `notify_on_all_expectation_failures` (Boolean): Should the user receive expectation failures and misses via email?
* `require_login_by` (String): Require user to login by specified date otherwise it will be disabled.
* `require_password_change` (Boolean): Is a password change required upon next user login?
* `responsible_group_id` (Long): ID of the internal Group responsible for this Partner User, overriding the Partner default.
* `responsible_user_id` (Long): ID of the internal User responsible for this Partner User, overriding the Partner default.
* `restapi_permission` (Boolean): Can this user access the Web app, Desktop app, SDKs, or REST API?  (All of these tools use the API internally, so this is one unified permission set.)
* `s3_compatible_endpoint_permission` (Boolean): Can the user access the S3-compatible endpoint? Defaults to true.
* `self_managed` (Boolean): Does this user manage it's own credentials or is it a shared/bot user?
* `sftp_permission` (Boolean): Can the user access with SFTP?
* `site_admin` (Boolean): Is the user an administrator for this site?
* `skip_welcome_screen` (Boolean): Skip Welcome page in the UI?
* `ssl_required` (String): SSL required setting
* `ftp_tls_session_reuse_required` (String): FTP TLS session reuse requirement: use_system_setting, always_require, or never_require
* `sso_strategy_id` (Long): SSO (Single Sign On) strategy ID for the user, if applicable.
* `require_2fa` (String): 2FA required setting. `use_system_setting` uses the site-wide setting, including SSO exemptions. `always_require` and `never_require` override the site-wide setting when user-level overrides are allowed.
* `tags` (String): Comma-separated list of Tags for this user. Tags are used for other features, such as UserLifecycleRules, which can target specific tags.  Tags must only contain lowercase letters, numbers, and hyphens.
* `time_zone` (String): User time zone
* `user_root` (String): If filesystem layout is user_root, this path is the root path the user is fixed to for all interfaces. If the filesystem layout is site_root or partner_root, this acts as a root folder only for FTP and SFTP (SFTP applicability also requires a site-wide setting to be set). For partner_root layout, this path is relative to the Partner root folder for all callers and blank opts out of an additional protocol root. In this situation, this path is not applied to the API, Desktop, or Web interface.
* `user_home` (String): Home folder for FTP/SFTP. For users with the partner_root filesystem layout, this path is relative to the Partner root folder. In all other cases, it is an absolute path. Only applies to FTP and SFTP, and not any other interface.
* `workspace_admin` (Boolean): Whether the user is an administrator of their own Custom Workspace. Does not reflect administration granted through Permissions.
* `username` (String): User's username
* `workspace_id` (Long): Workspace ID. Only Site Administrators can change this field. Values supplied by Workspace Administrators, Group Administrators, or other non-Site Administrators using `/user` are ignored.
* `clear_2fa` (Boolean): If true when changing authentication_method from `password` to `sso`, remove all two-factor methods; ignored in all other cases. Whenever this is true and the user has a two-factor method whose setup is complete, the request requires re-authentication.
* `convert_to_partner_user` (Boolean): Required when assigning a Partner to an existing non-Partner user. If true, convert the user by assigning the partner_id provided.


---

## Delete User

```java
User user = User.find(1L, null, null);
HashMap<String, Object> parameters = new HashMap<>();
parameters.put("new_owner_id", 1L);
parameters.put("revoke_bundles", false);
user.delete(parameters);
```

### Parameters

* `id` (Long): Required - User ID.
* `new_owner_id` (Long): Provide a User ID here to transfer ownership of certain resources such as Automations and Share Links (Bundles) to that new user.
* `revoke_bundles` (Boolean): If true, revokes all Share Links owned by the deleted user in every Workspace and Child Site, in the background. Cannot be used with `new_owner_id`.
